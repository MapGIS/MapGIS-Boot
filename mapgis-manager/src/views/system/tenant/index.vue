<template>
  <page-header-wrapper>
    <a-card :bordered="false">
      <!-- 条件搜索 -->
      <div class="table-page-search-wrapper">
        <a-form layout="inline">
          <a-row :gutter="48">
            <a-col :md="8" :sm="24">
              <a-form-item :label="$t('security.tenant.tenant.name')" prop="tenantName">
                <a-input
                  v-model="queryParam.tenantName"
                  :placeholder="$t('please.prefix.input', { content: $t('security.tenant.tenant.name') })"
                  allow-clear
                />
              </a-form-item>
            </a-col>
            <a-col :md="8" :sm="24">
              <a-form-item :label="$t('security.tenant.tenant.key')">
                <a-input
                  v-model="queryParam.tenantKey"
                  :placeholder="$t('please.prefix.input', { content: $t('security.tenant.tenant.key') })"
                  allow-clear
                />
              </a-form-item>
            </a-col>
            <template v-if="advanced">
              <a-col :md="8" :sm="24">
                <a-form-item :label="$t('security.tenant.tenant.admin.username')" prop="userName">
                  <a-input
                    v-model="queryParam.userName"
                    :placeholder="$t('please.prefix.input', { content: $t('security.tenant.tenant.admin.username') })"
                    allow-clear
                  />
                </a-form-item>
              </a-col>
              <a-col :md="8" :sm="24">
                <a-form-item :label="$t('status')" prop="status">
                  <a-select
                    :placeholder="$t('please.prefix.select', { content: $t('status') })"
                    v-model="queryParam.status"
                    style="width: 100%"
                    allow-clear
                  >
                    <a-select-option v-for="(d, index) in statusOptions" :key="index" :value="d.dictValue">{{
                      d.dictLabel
                    }}</a-select-option>
                  </a-select>
                </a-form-item>
              </a-col>
              <a-col :md="8" :sm="24">
                <a-form-item :label="$t('security.tenant.tenant.end.time')">
                  <a-range-picker
                    style="width: 100%"
                    v-model="daterangeTenantTime"
                    valueFormat="YYYY-MM-DD"
                    format="YYYY-MM-DD"
                    allow-clear
                  />
                </a-form-item>
              </a-col>
            </template>
            <a-col :md="(!advanced && 8) || 24" :sm="24">
              <span
                class="table-page-search-submitButtons"
                :style="(advanced && { float: 'right', overflow: 'hidden' }) || {}"
              >
                <a-button type="primary" @click="handleQuery"><a-icon type="search" />{{ $t('query') }}</a-button>
                <a-button style="margin-left: 8px" @click="resetQuery">
                  <a-icon type="redo" />{{ $t('reset') }}
                </a-button>
                <a @click="toggleAdvanced" style="margin-left: 8px">
                  {{ advanced ? $t('collapse') : $t('expand') }}
                  <a-icon :type="advanced ? 'up' : 'down'" />
                </a>
              </span>
            </a-col>
          </a-row>
        </a-form>
      </div>
      <!-- 操作 -->
      <div class="table-operations">
        <a-button type="primary" @click="$refs.createForm.handleAdd()" v-hasPermi="['system:tenant:add']">
          <a-icon type="plus" />{{ $t('add') }}
        </a-button>
        <a-button
          type="primary"
          :disabled="single"
          @click="$refs.createForm.handleUpdate(undefined, ids)"
          v-hasPermi="['system:tenant:edit']"
        >
          <a-icon type="edit" />{{ $t('modify') }}
        </a-button>
        <a-button type="danger" :disabled="multiple" @click="handleDelete" v-hasPermi="['system:tenant:remove']">
          <a-icon type="delete" />{{ $t('delete') }}
        </a-button>
        <a-button type="primary" @click="handleExport" v-hasPermi="['system:tenant:export']">
          <a-icon type="download" />{{ $t('export') }}
        </a-button>
        <table-setting
          :style="{ float: 'right' }"
          :table-size.sync="tableSize"
          v-model="columns"
          :refresh-loading="loading"
          @refresh="getList"
        />
      </div>
      <!-- 增加修改 -->
      <create-form ref="createForm" :statusOptions="statusOptions" @ok="getList" />
      <!-- 数据展示 -->
      <a-table
        :loading="loading"
        :size="tableSize"
        rowKey="tenantId"
        :columns="columns"
        :data-source="list"
        :row-selection="{ selectedRowKeys: selectedRowKeys, onChange: onSelectChange }"
        :pagination="false"
        :bordered="tableBordered"
      >
        <span slot="tenantPackageId" slot-scope="text, record">
          <template v-if="record.tenantPackageId">
            {{ getTenantPackageName(record.tenantPackageId) }}
          </template>
          <template v-else>
            <a-tag color="blue" style="margin-right: 0">{{ $t('security.tenant.tenant.system.tenant') }}</a-tag>
          </template>
        </span>
        <span slot="status" slot-scope="text, record">
          <a-tag color="blue" style="margin-right: 0" v-if="record.status === '0'"> {{ statusFormat(record) }}</a-tag>
          <a-tag color="red" style="margin-right: 0" v-else> {{ statusFormat(record) }}</a-tag>
        </span>
        <span slot="tenantTime" slot-scope="text, record">
          {{
            record.tenantTime
              ? parseTime(record.tenantTime, '{y}-{m}-{d}')
              : $t('security.tenant.tenant.end.time.forever')
          }}
        </span>
        <span slot="createTime" slot-scope="text, record">
          {{ parseTime(record.createTime) }}
        </span>
        <span slot="operation" slot-scope="text, record">
          <a
            @click="$refs.createForm.handleUpdate(record, undefined)"
            v-hasPermi="['system:tenant:edit']"
            v-if="record.tenantId !== 1"
          >
            <a-icon type="edit" />{{ $t('modify') }}
          </a>
          <a-divider type="vertical" v-hasPermi="['system:tenant:edit']" v-if="record.tenantId !== 1" />
          <a @click="handleSyncPackage(record)" v-hasPermi="['system:tenant:edit']" v-if="record.tenantId !== 1">
            <a-icon type="refresh" />{{ $t('security.tenant.tenant.sync') }}
          </a>
          <a-divider type="vertical" v-hasPermi="['system:tenant:remove']" v-if="record.tenantId !== 1" />
          <a @click="handleDelete(record)" v-hasPermi="['system:tenant:remove']" v-if="record.tenantId !== 1">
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
    </a-card>
  </page-header-wrapper>
</template>

<script>
import { listTenant, delTenant, syncTenantPackage } from '@/api/system/tenant'
import { getTenantPackageSimpleList } from '@/api/system/tenantPackage'
import CreateForm from './modules/CreateForm'
import { tableMixin } from '@/store/table-mixin'

export default {
  name: 'Tenant',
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
      // 状态数据字典
      statusOptions: [],
      // 租户套餐简单列表
      tenantPackageSimpleList: [],
      // 租赁结束时间时间范围
      daterangeTenantTime: [],
      // 查询参数
      queryParam: {
        tenantName: null,
        userName: null,
        tenantPackageId: null,
        tenantTime: null,
        status: null,
        pageNum: 1,
        pageSize: 10
      },
      columns: [
        {
          title: this.$t('id.suffix', { content: this.$t('security.tenant.tenant') }),
          dataIndex: 'tenantId',
          ellipsis: true,
          align: 'center',
          visible: false
        },
        {
          title: this.$t('security.tenant.tenant.name'),
          dataIndex: 'tenantName',
          ellipsis: true,
          align: 'center'
        },
        {
          title: this.$t('security.tenant.tenant.key'),
          dataIndex: 'tenantKey',
          ellipsis: true,
          align: 'center'
        },
        {
          title: this.$t('security.tenant.tenant.admin.username'),
          dataIndex: 'userName',
          ellipsis: true,
          align: 'center'
        },
        {
          title: this.$t('security.tenantPackage.tenantPackage'),
          dataIndex: 'tenantPackageId',
          scopedSlots: { customRender: 'tenantPackageId' },
          ellipsis: true,
          align: 'center'
        },
        {
          title: this.$t('security.tenant.tenant.description'),
          dataIndex: 'remark',
          align: 'left',
          visible: false
        },
        {
          title: this.$t('security.tenant.tenant.end.time'),
          dataIndex: 'tenantTime',
          scopedSlots: { customRender: 'tenantTime' },
          ellipsis: true,
          width: '16%',
          align: 'center'
        },
        {
          title: this.$t('status'),
          dataIndex: 'status',
          scopedSlots: { customRender: 'status' },
          width: '8%',
          align: 'center'
        },
        {
          title: this.$t('create.time'),
          dataIndex: 'createTime',
          scopedSlots: { customRender: 'createTime' },
          align: 'center',
          visible: false
        },
        {
          title: this.$t('operation'),
          dataIndex: 'operation',
          width: '18%',
          scopedSlots: { customRender: 'operation' },
          align: 'center'
        }
      ]
    }
  },
  filters: {},
  created() {
    this.getList()
    this.getDicts('sys_normal_disable').then(response => {
      this.statusOptions = response.data
    })
    getTenantPackageSimpleList().then(response => {
      this.tenantPackageSimpleList = response.data
    })
  },
  computed: {},
  watch: {},
  methods: {
    totalItems(total) {
      const totalText = this.$t('result.total')
      const itemsText = this.$t('result.items')
      return `${totalText} ${total} ${itemsText}`
    },
    /** 查询租户列表 */
    getList() {
      this.loading = true
      this.queryParam.params = {}
      if (
        this.daterangeTenantTime !== null &&
        this.daterangeTenantTime !== '' &&
        this.daterangeTenantTime.length !== 0
      ) {
        this.queryParam.params['beginTime'] = this.daterangeTenantTime[0]
        this.queryParam.params['endTime'] = this.daterangeTenantTime[1]
      }
      listTenant(this.queryParam).then(response => {
        this.list = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 字典状态字典翻译
    statusFormat(row) {
      return this.selectDictLabel(this.statusOptions, row.status)
    },
    getTenantPackageName(tenantPackageId) {
      const tenantPackage = this.tenantPackageSimpleList.find(item => item.tenantPackageId === tenantPackageId)
      if (tenantPackage) {
        return tenantPackage.tenantPackageName
      }

      return ''
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParam.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.daterangeTenantTime = []
      this.queryParam = {
        tenantName: undefined,
        userName: undefined,
        tenantPackageId: undefined,
        status: undefined,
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
      this.ids = this.selectedRows.map(item => item.tenantId)
      this.single = selectedRowKeys.length !== 1
      this.multiple = !selectedRowKeys.length
    },
    toggleAdvanced() {
      this.advanced = !this.advanced
    },
    /** 同步套餐按钮操作 */
    handleSyncPackage(row) {
      const that = this
      const tenantId = row.tenantId
      const tenantPackageId = row.tenantPackageId
      const messge = this.$t('security.tenant.tenant.sync.success')
      this.$confirm({
        title: this.$t('security.tenant.tenant.sync.confirm'),
        content: this.$t('currently.selected.name') + row.tenantName + this.$t('is.data'),
        onOk() {
          return syncTenantPackage(tenantId, tenantPackageId).then(() => {
            that.onSelectChange([], [])
            that.getList()
            that.$message.success(messge, 3)
          })
        },
        onCancel() {}
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const that = this
      const tenantIds = row.tenantId || this.ids
      const messge = this.$t('delete.success')
      this.$confirm({
        title: this.$t('confirm.selected.data.delete'),
        content: this.$t('currently.selected.number') + tenantIds + this.$t('is.data'),
        onOk() {
          return delTenant(tenantIds).then(() => {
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
            `${window._CONFIG['apiPathManagerPrefix']}/system/tenant/export`,
            {
              ...that.queryParam
            },
            `tenant_${new Date().getTime()}.xlsx`
          )
        },
        onCancel() {}
      })
    }
  }
}
</script>
