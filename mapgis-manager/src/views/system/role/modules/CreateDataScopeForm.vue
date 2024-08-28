<template>
  <pop-dialog
    :mode="formMode"
    :title="formTitle"
    width="35%"
    :visible="openDataScope"
    :loading="submitLoading"
    @ok="submitDataScope"
    @cancel="onClose"
  >
    <a-form-model ref="form" :model="form" v-bind="formLayout">
      <a-form-model-item :label="$t('role.name')" prop="roleName">
        <a-input v-model="form.roleName" :disabled="true" />
      </a-form-model-item>
      <a-form-model-item :label="$t('security.role.role.identification')" prop="roleKey">
        <a-input v-model="form.roleKey" :disabled="true" />
      </a-form-model-item>
      <a-form-model-item :label="$t('security.role.permission.scope')" prop="dataScope">
        <a-select
          :placeholder="$t('please.select')"
          v-model="form.dataScope"
          style="width: 100%"
          :disabled="updateDisable"
        >
          <a-select-option v-for="(d, index) in dataScopeOptions" :key="index" :value="d.value">{{
            d.label
          }}</a-select-option>
        </a-select>
      </a-form-model-item>
      <a-form-model-item :label="$t('security.role.data.permission')" v-show="form.dataScope == 2">
        <a-checkbox @change="handleCheckedTreeExpand($event)" :disabled="updateDisable">
          {{ $t('security.role.expand.collapse') }}
        </a-checkbox>
        <a-checkbox @change="handleCheckedTreeNodeAll($event)" :disabled="updateDisable">
          {{ $t('security.role.select.all.none') }}
        </a-checkbox>
        <a-checkbox
          @change="handleCheckedTreeConnect($event)"
          :checked="form.deptCheckStrictly"
          :disabled="updateDisable"
        >
          {{ $t('security.role.parent.child.linkage') }}
          <a-tooltip>
            <template slot="title">
              {{ $t('security.role.tooltip.info1') }}<br />
              {{ $t('security.role.tooltip.info2') }}
            </template>
            <a-icon type="question-circle-o" />
          </a-tooltip>
        </a-checkbox>
        <a-tree
          v-model="deptCheckedKeys"
          checkable
          :checkStrictly="!form.deptCheckStrictly"
          :expanded-keys="deptExpandedKeys"
          :auto-expand-parent="autoExpandParent"
          :tree-data="deptOptions"
          @check="onCheck"
          @expand="onExpandDept"
          :replaceFields="defaultProps"
          :disabled="updateDisable"
        />
      </a-form-model-item>
      <div class="bottom-control">
        <a-space>
          <a-button type="primary" :loading="submitLoading" @click="submitDataScope" :disabled="updateDisable">
            {{ $t('ok') }}
          </a-button>
          <a-button type="dashed" @click="cancel">{{ $t('cancel') }}</a-button>
        </a-space>
      </div>
    </a-form-model>
  </pop-dialog>
</template>

<script>
import { getRole, dataScope, deptTreeSelect } from '@/api/system/role'
import { formMixin } from '@/store/form-mixin'
import { treeFindParentIds } from '@/utils/common'

export default {
  name: 'CreateDataScopeForm',
  mixins: [formMixin],
  components: {},
  data() {
    return {
      submitLoading: false,
      // 数据范围选项
      dataScopeOptions: [
        {
          value: '1',
          label: this.$t('security.role.all.data.permission')
        },
        {
          value: '2',
          label: this.$t('security.role.custom.data.permission')
        },
        {
          value: '3',
          label: this.$t('security.role.data.permission.of.department')
        },
        {
          value: '4',
          label: this.$t('security.role.data.permission.of.department.and.below')
        },
        {
          value: '5',
          label: this.$t('security.role.only.my.data.permission')
        }
      ],
      deptExpandedKeys: [],
      autoExpandParent: false,
      deptCheckedKeys: [],
      halfCheckedKeys: [],
      // 部门列表
      deptOptions: [],
      formTitle: '',
      // 表单参数
      form: {
        roleId: undefined,
        roleName: undefined,
        roleKey: undefined,
        roleSort: 0,
        status: '0',
        deptIds: [],
        deptCheckStrictly: true,
        remark: undefined
      },
      // 是否显示弹出层（数据权限）
      openDataScope: false,
      deptExpand: true,
      deptNodeAll: false,
      defaultProps: {
        children: 'children',
        title: 'label',
        key: 'id'
      }
    }
  },
  filters: {},
  created() {},
  computed: {
    updateDisable() {
      return this.form.isSys !== undefined && this.form.isSys === 1
    },
    parentChildrenUpdateDisable() {
      return (this.form.isSys !== undefined && this.form.isSys === 1) || this.deptCheckedKeys.length > 0
    }
  },
  watch: {},
  methods: {
    onExpandDept(expandedKeys) {
      this.deptExpandedKeys = expandedKeys
      this.autoExpandParent = false
    },
    // 所有部门节点数据
    getDeptAllCheckedKeys() {
      // 全选与半选
      return this.deptCheckedKeys.concat(this.halfCheckedKeys)
    },
    getAllDeptNode(nodes) {
      if (!nodes || nodes.length === 0) {
        return []
      }
      nodes.forEach(node => {
        this.deptCheckedKeys.push(node.id)
        return this.getAllDeptNode(node.children)
      })
    },
    // 回显过滤
    selectNodefilter(nodes, parentIds) {
      if (!nodes || nodes.length === 0) {
        return
      }
      nodes.forEach(node => {
        // 父子关联模式且当前元素有父级
        const currentIndex = this.deptCheckedKeys.indexOf(node.id)
        // 当前节点存在,且父节点不存在，则说明父节点应是半选中状态
        // parentIds没有数据的时候认为是顶级菜单，不用给半选中状态
        if (currentIndex > -1 && parentIds && parentIds.length > 0) {
          parentIds.forEach(parentId => {
            if (this.halfCheckedKeys.indexOf(parentId) === -1) {
              this.halfCheckedKeys.push(parentId)
            }
          })
          parentIds = []
        }
        // 防重
        const isExist = this.halfCheckedKeys.indexOf(node.id)
        const isExistParentIds = parentIds.indexOf(node.id)
        const newParentIds = [...parentIds]
        if (isExist === -1 && isExistParentIds === -1 && currentIndex === -1) {
          newParentIds.push(node.id)
        }
        this.selectNodefilter(node.children, parentIds)
      })
    },
    handleCheckedTreeNodeAll(value) {
      if (value.target.checked) {
        this.deptCheckedKeys = []
        this.getAllDeptNode(this.deptOptions)
      } else {
        this.deptCheckedKeys = []
        this.halfCheckedKeys = []
      }
    },
    handleCheckedTreeExpand(value) {
      if (value.target.checked) {
        const treeList = this.deptOptions
        for (let i = 0; i < treeList.length; i++) {
          this.deptExpandedKeys.push(treeList[i].id)
        }
      } else {
        this.deptExpandedKeys = []
      }
    },
    // 树权限（父子联动）
    handleCheckedTreeConnect(value) {
      this.form.deptCheckStrictly = !this.form.deptCheckStrictly
    },
    /** 根据角色ID查询部门树结构 */
    getDeptTree(roleId) {
      return deptTreeSelect(roleId).then(response => {
        this.deptOptions = response.depts
        return response
      })
    },
    onCheck(checkedKeys, info) {
      if (!this.form.deptCheckStrictly) {
        let currentCheckedKeys = []
        if (this.deptCheckedKeys.checked) {
          currentCheckedKeys = currentCheckedKeys.concat(this.deptCheckedKeys.checked)
        }
        if (this.deptCheckedKeys.halfChecked) {
          currentCheckedKeys = currentCheckedKeys.concat(this.deptCheckedKeys.halfChecked)
        }
        this.deptCheckedKeys = currentCheckedKeys
      } else {
        // 半选节点
        this.halfCheckedKeys = info.halfCheckedKeys
        this.deptCheckedKeys = checkedKeys
      }
    },
    onClose() {
      this.openDataScope = false
    },
    // 取消按钮
    cancel() {
      this.openDataScope = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.deptExpand = true
      this.deptNodeAll = false
      this.deptExpandedKeys = []
      this.autoExpandParent = false
      this.deptCheckedKeys = []
      this.halfCheckedKeys = []
      this.form = {
        roleId: undefined,
        roleName: undefined,
        roleKey: undefined,
        roleSort: 0,
        status: '0',
        deptIds: [],
        deptCheckStrictly: true,
        remark: undefined
      }
    },
    /** 分配数据权限操作 */
    handleDataScope(row) {
      this.reset()
      const deptTreeSelect = this.getDeptTree(row.roleId)
      getRole(row.roleId).then(response => {
        this.form = response.data
        this.openDataScope = true
        this.$nextTick(() => {
          deptTreeSelect.then(res => {
            this.deptCheckedKeys = res.checkedKeys
            // 过滤回显时的半选中node(父)
            if (this.form.deptCheckStrictly) {
              this.deptCheckedKeys.forEach(id => {
                const parentIds = treeFindParentIds(this.deptOptions, id)
                parentIds.forEach(nodeId => {
                  if (!this.deptCheckedKeys.includes(nodeId) && !this.halfCheckedKeys.includes(nodeId)) {
                    this.halfCheckedKeys.push(nodeId)
                  }
                })
              })
            }
          })
        })
        this.formTitle = this.$t('security.role.assign.data.permission')
      })
    },
    /** 提交按钮（数据权限） */
    submitDataScope: function () {
      if (this.updateDisable) {
        this.openDataScope = false
        this.$emit('ok')
        return
      }

      if (this.form.roleId !== undefined) {
        this.form.deptIds = this.getDeptAllCheckedKeys()
        this.submitLoading = true
        const modifyMessage = this.$t('modify.success')
        dataScope(this.form)
          .then(response => {
            this.$message.success(modifyMessage, 3)
            this.openDataScope = false
            this.$emit('ok')
          })
          .finally(() => {
            this.submitLoading = false
          })
      }
    }
  }
}
</script>
