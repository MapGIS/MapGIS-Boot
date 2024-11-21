<template>
  <div>
    <a-select
      style="width: 200px"
      :placeholder="$t('please.prefix.select', { content: $t('tenant') })"
      allowClear
      @change="handleTenantSelectChange"
    >
      <a-select-option v-for="tenant in tenantList" :key="tenant.tenantId" :value="tenant.tenantId">
        {{ tenant.tenantName }}
      </a-select-option>
    </a-select>
  </div>
</template>

<script>
import { listTenant, dynamicClear, dynamicTenant } from '@/api/system/tenant'

export default {
  name: 'MultiTenantSwitch',
  data() {
    return {
      tenantList: [],
      switched: false
    }
  },
  mounted() {
    this.getTenantList()
  },
  methods: {
    getTenantList() {
      const queryParam = {
        pageNum: 1,
        pageSize: 1000,
        status: 0
      }
      listTenant(queryParam).then(response => {
        this.tenantList = response.rows
      })
    },
    async handleTenantSelectChange(value) {
      if (value) {
        await dynamicTenant(value)
        this.switched = true
      } else {
        await dynamicClear()
        this.switched = false
      }

      this.$store.dispatch('generateRoutes', { tenantId: value })
      this.$router.push({ path: '/' })
      this.$emit('change', this.switched)
    }
  }
}
</script>
