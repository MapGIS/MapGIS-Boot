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

      this.$store.dispatch('generateRoutes', { tenantId: value }).then(() => {
        // 判断当前路由是否在新的路由中有效，如果有效，则继续保留，如果无效，则跳转到根目录

        const path = this.$route.path
        const query = this.$route.query
        const that = this
        if (this.isRouteExist(this.$store.getters.addRouters, this.$route.path)) {
          this.$router.push({ path: '/' }).then(() => {
            that.$router.push({ path, query })
          })
        } else {
          this.$router.push({ path: '/' })
        }

        this.$emit('change', this.switched)
      })
    },
    isRouteExist(routers, path) {
      return routers.some(router => {
        if (router.path === path) {
          return true
        } else if (router.children && Array.isArray(router.children)) {
          return this.isRouteExist(router.children, path)
        }

        return false
      })
    }
  }
}
</script>
