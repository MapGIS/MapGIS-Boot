<template>
  <a-card :bordered="false" :bodyStyle="{ padding: '0' }">
    <!-- 条件搜索 -->
    <div class="table-page-search-wrapper">
      <a-form layout="inline">
        <a-row :gutter="48">
          <a-col :md="8" :sm="24">
            <a-form-item :label="$t('username')" prop="registeredUserName">
              <a-input
                v-model="queryParam.registeredUserName"
                :placeholder="$t('please.prefix.input', { content: $t('username') })"
                allow-clear
              />
            </a-form-item>
          </a-col>
          <a-col :md="8" :sm="24">
            <a-form-item :label="$t('user.nickname')" prop="registeredNickName">
              <a-input
                v-model="queryParam.registeredNickName"
                :placeholder="$t('please.prefix.input', { content: $t('user.nickname') })"
                allow-clear
              />
            </a-form-item>
          </a-col>
          <a-col :md="(!advanced && 8) || 24" :sm="24">
            <span
              class="table-page-search-submitButtons"
              :style="(advanced && { float: 'right', overflow: 'hidden' }) || {}"
            >
              <a-button type="primary" @click="handleQuery"><a-icon type="search" />{{ $t('query') }}</a-button>
              <a-button style="margin-left: 8px" @click="resetQuery">
                <a-icon type="redo" />{{ $t('reset') }}
              </a-button>
            </span>
          </a-col>
        </a-row>
      </a-form>
    </div>
    <!-- 操作 -->
    <div class="table-operations">
      <a-button type="primary" :disabled="multiple" @click="handleApprove" v-hasPermi="['system:user:edit']">
        <a-icon type="check-circle" /> {{ $t('security.user.check.approved') }}
      </a-button>
      <a-button
        type="primary"
        :disabled="multiple"
        @click="rejectModal.visible = true"
        v-hasPermi="['system:user:edit']"
      >
        <a-icon type="minus-circle" />{{ $t('security.user.check.reject') }}
      </a-button>
      <a-button type="danger" :disabled="multiple" @click="handleDelete" v-hasPermi="['system:user:remove']">
        <a-icon type="delete" />{{ $t('delete') }}
      </a-button>
      <table-setting
        :style="{ float: 'right' }"
        :table-size.sync="tableSize"
        v-model="columns"
        :refresh-loading="loading"
        @refresh="getList"
      />
    </div>
    <!-- 数据展示 -->
    <a-table
      :loading="loading"
      :size="tableSize"
      rowKey="registeredUserId"
      :columns="columns"
      :data-source="list"
      :row-selection="{ selectedRowKeys: selectedRowKeys, onChange: onSelectChange }"
      :pagination="false"
      :bordered="tableBordered"
    >
      <span slot="email" slot-scope="text, record">
        {{ parseEmail(parseRegisiteredInfo(record.registeredInfo)) }}
      </span>
      <span slot="deptId" slot-scope="text, record">
        {{ parseDepartment(record.deptId) }}
      </span>
      <span slot="roles" slot-scope="text, record">
        {{ parseRoles(parseRegisiteredInfo(record.registeredInfo)) }}
      </span>
      <span slot="createTime" slot-scope="text, record">
        {{ parseTime(record.createTime) }}
      </span>
    </a-table>
    <!-- 分页 -->
    <a-pagination
      class="ant-table-pagination"
      show-size-changer
      show-quick-jumper
      :current="queryParam.pageNum"
      :total="total"
      :page-size="queryParam.pageSize"
      :showTotal="totalItems"
      @showSizeChange="onShowSizeChange"
      @change="changeSize"
    />
    <a-modal
      :title="$t('security.user.check.reject.reason')"
      :visible="rejectModal.visible"
      :confirm-loading="rejectModal.loading"
      @ok="handleReject"
      @cancel="handleRejectModalClose"
    >
      <a-form-model
        ref="rejectForm"
        :model="rejectForm"
        :rules="rejectRules"
        :label-col="{ span: 6 }"
        :wrapper-col="{ span: 16 }"
      >
        <a-form-model-item :label="$t('security.user.check.reject.reason')" prop="reason">
          <a-textarea
            v-model="rejectForm.reason"
            :placeholder="$t('please.prefix.input', { content: $t('security.user.check.reject.reason') })"
            :auto-size="{ minRows: 3 }"
          />
        </a-form-model-item>
      </a-form-model>
    </a-modal>
  </a-card>
</template>

<script>
import { listRegisteredUser, checkRegisteredUser, delRegisteredUser } from '@/api/system/registeredUser'
import { listDept } from '@/api/system/dept'
import { listRole } from '@/api/system/role'
import { tableMixin } from '@/store/table-mixin'

export default {
  name: 'UserCheck',
  components: {},
  mixins: [tableMixin],
  data() {
    return {
      list: [],
      roleList: [],
      deptList: [],
      selectedRowKeys: [],
      selectedRows: [],
      // 高级搜索 展开/关闭
      advanced: false,
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      ids: [],
      loading: false,
      total: 0,
      // 查询参数
      queryParam: {
        registeredUserName: null,
        registeredNickName: null,
        pageNum: 1,
        pageSize: 10
      },
      columns: [
        {
          title: this.$t('username'),
          dataIndex: 'registeredUserName',
          ellipsis: true,
          align: 'left'
        },
        {
          title: this.$t('user.nickname'),
          dataIndex: 'registeredNickName',
          ellipsis: true,
          align: 'left'
        },
        {
          title: this.$t('email'),
          dataIndex: 'email',
          ellipsis: true,
          scopedSlots: { customRender: 'email' },
          align: 'left'
        },
        {
          title: this.$t('security.user.check.pending.department'),
          dataIndex: 'deptId',
          ellipsis: true,
          scopedSlots: { customRender: 'deptId' },
          align: 'left'
        },
        {
          title: this.$t('role'),
          dataIndex: 'roles',
          ellipsis: true,
          scopedSlots: { customRender: 'roles' },
          align: 'left'
        },
        {
          title: this.$t('security.user.check.registration.time'),
          dataIndex: 'createTime',
          width: 160,
          ellipsis: true,
          align: 'center'
        }
      ],
      rejectModal: {
        visible: false,
        loading: false
      },
      rejectForm: {
        reason: ''
      },
      rejectRules: {
        reason: [
          {
            required: true,
            message: this.$t('please.prefix.input', { content: this.$t('security.user.check.reject.reason') }),
            trigger: 'blur'
          }
        ]
      }
    }
  },
  filters: {},
  created() {
    this.getList()
    listRole().then(response => {
      this.roleList = response.rows
    })
    listDept().then(response => {
      this.deptList = response.data
    })
  },
  computed: {
    parseRegisiteredInfo() {
      return function (registeredInfo) {
        return JSON.parse(registeredInfo)
      }
    }
  },
  watch: {},
  methods: {
    totalItems(total) {
      const totalText = this.$t('result.total')
      const itemsText = this.$t('result.items')
      return `${totalText} ${total} ${itemsText}`
    },
    /** 查询用户注册列表 */
    getList() {
      this.loading = true
      listRegisteredUser(this.queryParam).then(response => {
        this.list = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParam.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.queryParam = {
        registeredUserName: undefined,
        registeredNickName: undefined,
        pageNum: 1,
        pageSize: 10
      }
      this.handleQuery()
    },
    onShowSizeChange(current, pageSize) {
      this.queryParam.pageSize = pageSize
      this.getList()
    },
    changeSize(current, pageSize) {
      this.queryParam.pageNum = current
      this.queryParam.pageSize = pageSize
      this.getList()
    },
    onSelectChange(selectedRowKeys, selectedRows) {
      this.selectedRowKeys = selectedRowKeys
      this.selectedRows = selectedRows
      this.ids = this.selectedRows.map(item => item.registeredUserId)
      this.single = selectedRowKeys.length !== 1
      this.multiple = !selectedRowKeys.length
    },
    toggleAdvanced() {
      this.advanced = !this.advanced
    },
    handleRejectModalClose() {
      this.$refs.rejectForm?.resetFields()
      this.rejectModal.visible = false
    },
    /** 审核通过 */
    handleApprove() {
      const that = this
      const registeredUsers = this.ids.map(id => {
        return {
          registeredUserId: id,
          // 1 表示审核通过
          checkStatus: 1
        }
      })
      const messge = this.$t('security.user.check.approved.success')
      this.$confirm({
        content: this.$t('security.user.check.approved.tip'),
        onOk() {
          return checkRegisteredUser(registeredUsers).then(() => {
            that.onSelectChange([], [])
            that.getList()
            that.$message.success(messge, 3)
          })
        },
        onCancel() {}
      })
    },
    /** 驳回 */
    handleReject() {
      const registeredUsers = this.ids.map(id => {
        return {
          registeredUserId: id,
          // 2 表示驳回
          checkStatus: 2,
          checkInfo: this.rejectForm.reason
        }
      })
      const messge = this.$t('security.user.check.reject.success')
      this.rejectModal.loading = true
      checkRegisteredUser(registeredUsers)
        .then(res => {
          this.onSelectChange([], [])
          this.getList()
          this.$message.success(messge, 3)
        })
        .finally(() => {
          this.handleRejectModalClose()
          this.rejectModal.loading = false
        })
    },
    /** 删除按钮操作 */
    handleDelete() {
      const that = this
      const registeredUserIds = this.ids
      const messge = this.$t('delete.success')
      this.$confirm({
        title: this.$t('confirm.selected.data.delete'),
        content: this.$t('currently.selected.number') + registeredUserIds + this.$t('is.data'),
        onOk() {
          return delRegisteredUser(registeredUserIds).then(() => {
            that.onSelectChange([], [])
            that.getList()
            that.$message.success(messge, 3)
          })
        },
        onCancel() {}
      })
    },
    parseDepartment(deptId) {
      const findedDept = this.deptList.find(dept => dept.deptId === deptId)
      return findedDept ? findedDept.deptName : ''
    },
    parseEmail(registeredInfo) {
      return registeredInfo.email
    },
    parseRoles(registeredInfo) {
      const roleNames = registeredInfo.roleIds.map(roleId => {
        const findedRole = this.roleList.find(role => role.roleId === roleId)
        return findedRole ? findedRole.roleName : ''
      })
      return roleNames.filter(item => item !== '').join(', ')
    }
  }
}
</script>
