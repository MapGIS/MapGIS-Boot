<template>
  <page-header-wrapper>
    <a-card :bordered="false">
      <!-- 条件搜索 -->
      <div class="table-page-search-wrapper">
        <a-form layout="inline">
          <a-row :gutter="48">
            <a-col :md="8" :sm="24">
              <a-form-item :label="$t('keyword')" prop="searchName">
                <a-input
                  v-model="queryParam.searchName"
                  :placeholder="$t('please.prefix.input', { content: $t('keyword') })"
                  allow-clear
                />
              </a-form-item>
            </a-col>
            <a-col :md="8" :sm="24">
              <a-form-item :label="$t('monitor.heartBeat.beat.time')">
                <a-range-picker
                  style="width: 100%"
                  v-model="dateRangeHeartBeatTime"
                  valueFormat="YYYY-MM-DD HH:mm:ss"
                  format="YYYY-MM-DD HH:mm:ss"
                  allow-clear
                  :show-time="{ format: 'HH:mm:ss' }"
                  :placeholder="[$t('start.time'), $t('end.time')]"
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
      <div class="table-operations" style="overflow: hidden">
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
        rowKey="heartBeatId"
        :columns="columns"
        :data-source="list"
        :pagination="false"
        :bordered="tableBordered"
      >
        <span slot="processStartTime" slot-scope="text, record">
          {{ parseTime(record.processStartTime) }}
        </span>
        <span slot="heartBeatTime" slot-scope="text, record">
          {{ parseTime(record.heartBeatTime) }}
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
import { listHeartBeat } from '@/api/system/heartBeat'
import { tableMixin } from '@/store/table-mixin'

export default {
  name: 'HeartBeat',
  components: {},
  mixins: [tableMixin],
  data() {
    return {
      list: [],
      // 高级搜索 展开/关闭
      advanced: false,
      loading: false,
      total: 0,
      // 心跳时间时间范围
      dateRangeHeartBeatTime: [],
      // 查询参数
      queryParam: {
        searchName: null,
        beginTime: null,
        endTime: null,
        pageNum: 1,
        pageSize: 10
      },
      columns: [
        {
          title: this.$t('monitor.heartBeat.project.path'),
          dataIndex: 'projectPath',
          ellipsis: true,
          align: 'left'
        },
        {
          title: this.$t('monitor.heartBeat.server.ip'),
          dataIndex: 'serverIp',
          ellipsis: true,
          align: 'left'
        },
        {
          title: this.$t('monitor.heartBeat.process.no'),
          dataIndex: 'processNo',
          width: 100,
          ellipsis: true,
          align: 'center'
        },
        {
          title: this.$t('monitor.heartBeat.process.start.time'),
          dataIndex: 'processStartTime',
          scopedSlots: { customRender: 'processStartTime' },
          width: 160,
          ellipsis: true,
          align: 'center'
        },
        {
          title: this.$t('monitor.heartBeat.beat.time'),
          dataIndex: 'heartBeatTime',
          scopedSlots: { customRender: 'heartBeatTime' },
          width: 160,
          ellipsis: true,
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
    /** 查询系统心跳列表 */
    getList() {
      this.loading = true
      this.queryParam.beginTime = null
      this.queryParam.endTime = null
      if (
        this.dateRangeHeartBeatTime !== null &&
        this.dateRangeHeartBeatTime !== '' &&
        this.dateRangeHeartBeatTime.length !== 0
      ) {
        this.queryParam['beginTime'] = this.dateRangeHeartBeatTime[0]
        this.queryParam['endTime'] = this.dateRangeHeartBeatTime[1]
      }
      listHeartBeat(this.queryParam).then(response => {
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
      this.dateRangeHeartBeatTime = []
      this.queryParam = {
        searchName: undefined,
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
    toggleAdvanced() {
      this.advanced = !this.advanced
    }
  }
}
</script>
