<template>
  <pop-dialog
    :mode="formMode"
    :title="formTitle"
    width="35%"
    :visible="open"
    :loading="submitLoading"
    @ok="submitForm"
    @cancel="onClose"
  >
    <a-form-model ref="form" :model="form" :rules="rules" v-bind="formLayout">
      <a-form-model-item :label="$t('security.tenantPackage.tenantPackage.name')" prop="tenantPackageName">
        <a-input
          v-model="form.tenantPackageName"
          :placeholder="$t('please.prefix.input', { content: $t('security.tenantPackage.tenantPackage.name') })"
        />
      </a-form-model-item>
      <a-form-model-item :label="$t('status')" prop="status">
        <a-radio-group v-model="form.status" button-style="solid">
          <a-radio-button v-for="(d, index) in statusOptions" :key="index" :value="d.dictValue">
            {{ d.dictLabel }}
          </a-radio-button>
        </a-radio-group>
      </a-form-model-item>
      <a-form-model-item :label="$t('security.tenantPackage.tenantPackage.description')" prop="remark">
        <a-input
          v-model="form.remark"
          :placeholder="$t('please.input')"
          type="textarea"
          allow-clear
          :disabled="updateDisable"
        />
      </a-form-model-item>
      <a-form-model-item :label="$t('security.role.menu.permission')">
        <a-checkbox @change="handleCheckedTreeExpand($event)" :disabled="updateDisable">
          {{ $t('security.role.expand.collapse') }}
        </a-checkbox>
        <a-checkbox @change="handleCheckedTreeNodeAll($event)" :disabled="updateDisable">
          {{ $t('security.role.select.all.none') }}
        </a-checkbox>
        <a-tree
          v-model="menuCheckedKeys"
          checkable
          :checkStrictly="!menuCheckStrictly"
          :expanded-keys="menuExpandedKeys"
          :auto-expand-parent="autoExpandParent"
          :tree-data="menuOptions"
          @check="onCheck"
          @expand="onExpandMenu"
          :replaceFields="defaultProps"
          :disabled="updateDisable"
        />
      </a-form-model-item>
      <div class="bottom-control">
        <a-space>
          <a-button type="primary" :loading="submitLoading" @click="submitForm">{{ $t('save') }}</a-button>
          <a-button type="dashed" @click="cancel">{{ $t('cancel') }}</a-button>
        </a-space>
      </div>
    </a-form-model>
  </pop-dialog>
</template>

<script>
import { getTenantPackage, addTenantPackage, updateTenantPackage } from '@/api/system/tenantPackage'
import { treeselect as menuTreeselect } from '@/api/system/menu'
import { formMixin } from '@/store/form-mixin'

export default {
  name: 'CreateForm',
  mixins: [formMixin],
  props: {
    statusOptions: {
      type: Array,
      required: true
    }
  },
  components: {},
  data() {
    return {
      // 禁止分配的路由列表
      disabledAllocatedRouteList: ['/security/tenantPackage', '/security/tenant'],
      // 禁止分配的菜单列表
      disabledAllocatedMenuList: [],
      submitLoading: false,
      menuExpandedKeys: [],
      autoExpandParent: false,
      menuCheckedKeys: [],
      halfCheckedKeys: [],
      menuOptions: [],
      formTitle: '',
      // 表单参数
      form: {
        tenantPackageName: null,
        menuIds: null,
        status: '0',
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null
      },
      // 1增加,2修改
      formType: 1,
      open: false,
      menuExpand: false,
      menuNodeAll: false,
      rules: {
        tenantPackageName: [
          {
            required: true,
            message: this.$t('not.empty.suffix', { content: this.$t('security.tenantPackage.tenantPackage.name') }),
            trigger: 'blur'
          }
        ]
      },
      defaultProps: {
        children: 'children',
        title: 'label',
        key: 'id'
      },
      // 父子关联
      menuCheckStrictly: true
    }
  },
  filters: {},
  created() {},
  computed: {
    updateDisable() {
      return false
    }
  },
  watch: {},
  mounted() {
    this.initDisabledAllocatedMenusList()
  },
  methods: {
    onExpandMenu(expandedKeys) {
      this.menuExpandedKeys = expandedKeys
      this.autoExpandParent = false
    },
    /** 查询菜单树结构 */
    getMenuTreeselect() {
      menuTreeselect({ visible: '0', status: '0' }).then(response => {
        // 根据要禁用的菜单列表，禁用menuOptions里面的内容
        // 对于每一个子菜单项，比较他的层级菜单数组是否在禁用的列表中，如果在，则禁用
        this.menuOptions = this.analyseMenus(response.data)
      })
    },
    // 所有菜单节点数据
    getMenuAllCheckedKeys() {
      // 全选与半选
      return this.menuCheckedKeys.concat(this.halfCheckedKeys)
    },
    getAllMenuNode(nodes) {
      if (!nodes || nodes.length === 0) {
        return []
      }
      nodes.forEach(node => {
        this.menuCheckedKeys.push(node.id)
        return this.getAllMenuNode(node.children)
      })
    },
    handleCheckedTreeNodeAll(value) {
      if (value.target.checked) {
        this.menuCheckedKeys = []
        this.getAllMenuNode(this.menuOptions)
      } else {
        this.menuCheckedKeys = []
        this.halfCheckedKeys = []
      }
    },
    handleCheckedTreeExpand(value) {
      if (value.target.checked) {
        const treeList = this.menuOptions
        for (let i = 0; i < treeList.length; i++) {
          this.menuExpandedKeys.push(treeList[i].id)
        }
      } else {
        this.menuExpandedKeys = []
      }
    },
    onCheck(checkedKeys, info) {
      // 半选节点
      this.halfCheckedKeys = info.halfCheckedKeys
      this.menuCheckedKeys = checkedKeys
    },
    onClose() {
      this.open = false
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.formType = 1
      this.menuExpand = false
      this.menuNodeAll = false
      this.menuExpandedKeys = []
      this.autoExpandParent = false
      this.menuCheckedKeys = []
      this.halfCheckedKeys = []
      this.form = {
        tenantPackageName: null,
        menuIds: null,
        status: '0',
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null
      }
    },
    /** 新增按钮操作 */
    handleAdd(row) {
      this.reset()
      this.getMenuTreeselect()
      this.formType = 1
      this.open = true
      this.formTitle = this.$t('add')
    },
    /** 修改按钮操作 */
    handleUpdate(row, ids) {
      this.reset()
      this.formType = 2
      const tenantPackageId = row ? row.tenantPackageId : ids
      getTenantPackage(tenantPackageId).then(response => {
        this.form = response.data
        this.open = true
        menuTreeselect({ visible: '0', status: '0' }).then(response => {
          // 根据要禁用的菜单列表，禁用menuOptions里面的内容
          // 对于每一个子菜单项，比较他的层级菜单数组是否在禁用的列表中，如果在，则禁用
          this.menuOptions = this.analyseMenus(response.data)
          // 拿到存储的选择的菜单ID（包括选择和半选）
          if (this.form.menuIds.length > 0) {
            const storedMenuAllCheckedKeys = this.form.menuIds.split(',').map(id => parseInt(id))
            // 从menuOptions中过滤出当前选择菜单的父节点
            storedMenuAllCheckedKeys.forEach(id => {
              const parentIds = this.findMenuParentIds(this.menuOptions, id)
              parentIds.forEach(nodeId => {
                if (storedMenuAllCheckedKeys.includes(nodeId) && !this.halfCheckedKeys.includes(nodeId)) {
                  this.halfCheckedKeys.push(nodeId)
                }
              })
            })

            // 设置选中
            this.menuCheckedKeys = storedMenuAllCheckedKeys.filter(id => !this.halfCheckedKeys.includes(id))
          }
        })
        this.formTitle = this.$t('modify')
      })
    },
    /** 提交按钮 */
    submitForm: function () {
      this.$refs.form.validate(valid => {
        if (valid) {
          this.submitLoading = true
          if (this.form.tenantPackageId !== undefined && this.form.tenantPackageId !== null) {
            const modifyMessage = this.$t('modify.success')
            this.form.menuIds = [...this.getMenuAllCheckedKeys()].toString()
            updateTenantPackage(this.form)
              .then(response => {
                this.$message.success(modifyMessage, 3)
                this.open = false
                this.$emit('ok')
              })
              .finally(() => {
                this.submitLoading = false
              })
          } else {
            const addMessage = this.$t('add.success')
            this.form.menuIds = [...this.getMenuAllCheckedKeys()].toString()
            addTenantPackage(this.form)
              .then(response => {
                this.$message.success(addMessage, 3)
                this.open = false
                this.$emit('ok')
              })
              .finally(() => {
                this.submitLoading = false
              })
          }
        } else {
          return false
        }
      })
    },
    findMenuParentIds(nodes, nodeId, parentIds = []) {
      if (!nodes) {
        return []
      }
      for (const node of nodes) {
        if (node.id === nodeId) {
          return parentIds
        }
        parentIds.push(node.id)
        if (node.children) {
          const findChildren = this.findMenuParentIds(node.children, nodeId, parentIds)
          if (findChildren.length) return findChildren
        }
        parentIds.pop()
      }
      return []
    },
    initDisabledAllocatedMenusList() {
      // 获取到整个路由菜单
      const routes = this.$store.getters.addRouters.find(item => item.path === '/')
      let menus = (routes && routes.children) || []

      // 去除隐藏的路由菜单
      menus = this.removeHiddenMenus(menus)

      // 根据要禁用的路由找到要禁用的菜单，菜单项返回为数组['第一级菜单','第二级菜单',...,'第N级菜单']
      const menuLevelsList = []
      this.disabledAllocatedRouteList.map(route => {
        const menuLevelList = []
        if (this.isRouteExist(menus, route, menuLevelList)) {
          menuLevelsList.push(menuLevelList)
        }
      })

      this.disabledAllocatedMenuList = menuLevelsList
    },
    analyseMenus(originMenuList, parentLabelLevels) {
      originMenuList.forEach(menu => {
        let labelLevels = []
        if (parentLabelLevels) {
          labelLevels = labelLevels.concat(parentLabelLevels)
        }
        labelLevels.push(menu.label)

        // 如果labelLevels在disabledAllocatedMenuList存在，则设置禁用属性
        let disabled = false
        if (
          this.disabledAllocatedMenuList.find(disableLabelLevels => {
            return JSON.stringify(disableLabelLevels) === JSON.stringify(labelLevels)
          })
        ) {
          this.$set(menu, 'disabled', true)
          disabled = true
        }

        if (menu.children && Array.isArray(menu.children)) {
          if (!disabled) {
            // 如果没有找到禁用的，继续遍历
            this.analyseMenus(menu.children, labelLevels)
          } else {
            // 如果找到了遍历的，直接禁用所有的子菜单
            this.disableMnus(menu.children)
          }
        }
      })

      return originMenuList
    },
    disableMnus(menus) {
      menus.forEach(menu => {
        this.$set(menu, 'disabled', true)
        if (menu.children && Array.isArray(menu.children)) {
          this.disableMnus(menu.children)
        }
      })
    },
    removeHiddenMenus(menus) {
      return menus.filter(item => {
        if (item.hidden) {
          return false
        }

        if (item.children && Array.isArray(item.children)) {
          item.children = this.removeHiddenMenus(item.children)

          if (item.children.length === 0) {
            return false
          }
        }

        return true
      })
    },
    isRouteExist(menus, path, ancestors) {
      return menus.some(item => {
        if (item.path === path) {
          ancestors.push(item.meta.title)
          return true
        } else if (item.children && Array.isArray(item.children)) {
          ancestors.push(item.meta.title)
          const exist = this.isRouteExist(item.children, path, ancestors)
          if (!exist) {
            ancestors.pop()
          }
          return exist
        }

        return false
      })
    }
  }
}
</script>
