<template>
  <div>
    <!-- 条件搜索 -->
    <div class="table-page-search-wrapper">
      <a-form layout="inline">
        <a-row :gutter="48">
          <a-col :md="8" :sm="24">
            <a-form-item :label="$t('security.accessControl.token.value')" prop="tokenValue">
              <a-input
                v-model="queryParam.tokenValue"
                :placeholder="$t('please.prefix.input', { content: $t('security.accessControl.token.value') })"
                allow-clear
              />
            </a-form-item>
          </a-col>
          <a-col :md="8" :sm="24">
            <a-form-item :label="$t('security.accessControl.token.owner')" prop="userName">
              <a-input
                v-model="queryParam.userName"
                :placeholder="$t('please.prefix.input', { content: $t('security.accessControl.token.owner') })"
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
      <a-button type="primary" @click="$refs.createForm.handleAdd()" v-hasPermi="['system:serviceToken:add']">
        <a-icon type="plus" />{{ $t('add') }}
      </a-button>
      <a-button
        type="primary"
        :disabled="single"
        @click="$refs.createForm.handleUpdate(undefined, ids)"
        v-hasPermi="['system:serviceToken:edit']"
      >
        <a-icon type="edit" />{{ $t('modify') }}
      </a-button>
      <a-button type="danger" :disabled="multiple" @click="handleDelete" v-hasPermi="['system:serviceToken:remove']">
        <a-icon type="delete" />{{ $t('delete') }}
      </a-button>
      <a-button type="primary" @click="handleExport" v-hasPermi="['system:serviceToken:export']">
        <a-icon type="download" />{{ $t('export') }}
      </a-button>
      <a-tooltip placement="top">
        <template slot="title">
          <span>{{ $t('security.accessControl.token.refresh.tip') }}</span>
        </template>
        <a-button @click="handleRefresh" v-hasPermi="['system:serviceToken:edit']">
          <a-icon type="sync" />{{ $t('security.accessControl.token.refresh') }}
        </a-button>
      </a-tooltip>
      <table-setting
        :style="{ float: 'right' }"
        :table-size.sync="tableSize"
        v-model="columns"
        :refresh-loading="loading"
        @refresh="getList"
      />
    </div>
    <!-- 增加修改 -->
    <create-form ref="createForm" @ok="getList" />
    <!-- 数据展示 -->
    <a-table
      :loading="loading"
      :size="tableSize"
      rowKey="serviceTokenId"
      :columns="columns"
      :data-source="list"
      :row-selection="{ selectedRowKeys: selectedRowKeys, onChange: onSelectChange }"
      :pagination="false"
      :bordered="tableBordered"
    >
      <template slot="limitType" slot-scope="text, record">
        {{ showType(record) }}
      </template>
      <span slot="expireTime" slot-scope="text, record">
        {{ parseTime(record.expireTime) }}
      </span>
      <template slot="duration" slot-scope="text, record"> {{ getDuration(record.duration) }} </template>
      <template slot="disabled" slot-scope="text, record">
        <a-popconfirm :ok-text="$t('yes')" :cancel-text="$t('no')" @confirm="confirmHandleStatus(record)">
          <span slot="title">
            {{
              $t('security.accessControl.token.confirm.switch.state', {
                operation: record.disabled === 1 ? $t('enable').toLowerCase() : $t('disable').toLowerCase(),
                username: record.userName
              })
            }}
          </span>
          <a-switch
            :checked="record.disabled === 0"
            :checked-children="$t('enable')"
            :un-checked-children="$t('disable')"
          ></a-switch>
        </a-popconfirm>
      </template>
      <span slot="operation" slot-scope="text, record">
        <a @click="handleCopy(record)"> <a-icon type="copy" />{{ $t('security.accessControl.token.copy') }} </a>
        <a-divider type="vertical" v-hasPermi="['system:serviceToken:edit']" />
        <a @click="$refs.createForm.handleUpdate(record, undefined)" v-hasPermi="['system:serviceToken:edit']">
          <a-icon type="edit" />{{ $t('modify') }}
        </a>
        <a-divider type="vertical" v-hasPermi="['system:serviceToken:remove']" />
        <a @click="handleDelete(record)" v-hasPermi="['system:serviceToken:remove']">
          <a-icon type="delete" />{{ $t('delete') }}
        </a>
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
  </div>
</template>

<script>
import { listToken, delToken, updateToken, refreshTokenCache } from '@/api/system/token'
import CreateForm from './modules/TokenCreateForm'
import { tableMixin } from '@/store/table-mixin'

export default {
  name: 'ServiceToken',
  components: {
    CreateForm
  },
  mixins: [tableMixin],
  data() {
    return {
      list: [],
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
        tokenValue: null,
        pageNum: 1,
        pageSize: 10
      },
      columns: [
        {
          title: this.$t('id.suffix', { content: this.$t('security.accessControl.token') }),
          dataIndex: 'serviceTokenId',
          width: 80,
          ellipsis: true,
          align: 'center',
          visible: false
        },
        {
          title: this.$t('security.accessControl.token.value'),
          dataIndex: 'tokenValue',
          ellipsis: true,
          align: 'left'
        },
        {
          title: this.$t('security.accessControl.token.limit.type'),
          dataIndex: 'limitType',
          width: 120,
          ellipsis: true,
          align: 'center',
          scopedSlots: { customRender: 'limitType' }
        },
        {
          title: this.$t('security.accessControl.token.duration'),
          dataIndex: 'duration',
          width: 100,
          ellipsis: true,
          align: 'center',
          scopedSlots: { customRender: 'duration' }
        },
        {
          title: this.$t('security.accessControl.token.expire.time'),
          dataIndex: 'expireTime',
          width: 150,
          scopedSlots: { customRender: 'expireTime' },
          ellipsis: true,
          align: 'center'
        },
        {
          title: this.$t('whether.to.enable'),
          dataIndex: 'disabled',
          width: 100,
          scopedSlots: { customRender: 'disabled' },
          ellipsis: true,
          align: 'center'
        },
        {
          title: this.$t('security.accessControl.token.owner'),
          align: 'center',
          width: 120,
          ellipsis: true,
          dataIndex: 'userName'
        },
        {
          title: this.$t('security.accessControl.token.create.by'),
          align: 'center',
          width: 120,
          ellipsis: true,
          dataIndex: 'createBy',
          visible: false
        },
        {
          title: this.$t('create.time'),
          align: 'center',
          width: 150,
          dataIndex: 'createTime'
        },
        {
          title: this.$t('operation'),
          dataIndex: 'operation',
          width: 220,
          scopedSlots: { customRender: 'operation' },
          align: 'center'
        }
      ]
    }
  },
  filters: {},
  created() {
    this.getList()
  },
  computed: {},
  watch: {},
  methods: {
    totalItems(total) {
      const totalText = this.$t('result.total')
      const itemsText = this.$t('result.items')
      return `${totalText} ${total} ${itemsText}`
    },
    // 显示令牌限制类型
    showType(record) {
      if (record.limitType === 1) {
        return this.$t('security.accessControl.token')
      }
      if (record.limitType === 2) {
        return this.$t('security.accessControl.token.ip')
      }
      if (record.limitType === 3) {
        return this.$t('security.accessControl.token.referer')
      }

      return this.$t('security.accessControl.token.unkown')
    },
    getDuration(duration) {
      if (parseInt(duration) === 0) {
        return this.$t('security.tenant.tenant.end.time.forever')
      }
      if (duration >= 365) {
        return duration / 365 + this.$t('security.accessControl.token.year')
      } else {
        return duration / 30 + this.$t('security.accessControl.token.month')
      }
    },
    /** 查询服务令牌列表 */
    getList() {
      this.loading = true
      listToken(this.queryParam).then(response => {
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
        tokenValue: undefined,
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
      this.ids = this.selectedRows.map(item => item.serviceTokenId)
      this.single = selectedRowKeys.length !== 1
      this.multiple = !selectedRowKeys.length
    },
    toggleAdvanced() {
      this.advanced = !this.advanced
    },
    /* 令牌状态修改 */
    confirmHandleStatus(row) {
      row.disabled = row.disabled === 0 ? 1 : 0
      const newRow = { serviceTokenId: row.serviceTokenId, disabled: row.disabled }
      updateToken(newRow)
        .then(() => {
          const successMessage = row.disabled === 0 ? this.$t('enable.success') : this.$t('disable.success')
          this.$message.success(successMessage, 3)
        })
        .catch(function () {
          const exceptionMessage = row.disabled === 0 ? this.$t('enable.exception') : this.$t('disable.exception')
          this.$message.error(exceptionMessage, 3)
        })
    },
    /** 复制令牌 */
    handleCopy(row) {
      this.$copyText(row.tokenValue)
        .then(message => {
          this.$message.success('复制完毕')
        })
        .catch(() => {
          this.$message.error('复制失败')
        })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const that = this
      const serviceTokenIds = row.serviceTokenId || this.ids
      const messge = this.$t('delete.success')
      this.$confirm({
        title: this.$t('confirm.selected.data.delete'),
        content: this.$t('currently.selected.number') + serviceTokenIds + this.$t('is.data'),
        onOk() {
          return delToken(serviceTokenIds).then(() => {
            that.onSelectChange([], [])
            that.getList()
            that.$message.success(messge, 3)
          })
        },
        onCancel() {}
      })
    },
    /** 导出按钮操作 */
    handleExport() {
      const that = this
      this.$confirm({
        title: this.$t('confirm.export'),
        content: this.$t('export.condition.data.description'),
        onOk() {
          that.download(
            `${window._CONFIG['apiPathManagerPrefix']}/system/token/export`,
            {
              ...that.queryParam
            },
            `token_${new Date().getTime()}.xlsx`
          )
        },
        onCancel() {}
      })
    },
    /** 刷新令牌缓存按钮操作 */
    handleRefresh() {
      refreshTokenCache().then(() => {
        this.$message.success(this.$t('refresh.success'), 3)
      })
    }
  }
}
</script>
