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
      <a-form-model-item :label="$t('security.tenant.tenant.name')" prop="tenantName">
        <a-input
          v-model="form.tenantName"
          :placeholder="$t('please.prefix.input', { content: $t('security.tenant.tenant.name') })"
          :disabled="form.tenantId !== undefined"
        />
      </a-form-model-item>
      <a-form-model-item :label="$t('security.tenant.tenant.key')" prop="tenantKey">
        <a-input
          v-model="form.tenantKey"
          :placeholder="$t('please.prefix.input', { content: $t('security.tenant.tenant.key') })"
          :disabled="form.tenantId !== undefined"
        />
      </a-form-model-item>
      <a-form-model-item :label="$t('security.tenant.tenant.admin.username')" prop="userName">
        <a-input
          v-model="form.userName"
          :placeholder="$t('please.prefix.input', { content: $t('security.tenant.tenant.admin.username') })"
          :disabled="form.tenantId !== undefined"
        />
      </a-form-model-item>
      <a-form-model-item
        :label="$t('security.tenant.tenant.admin.password')"
        prop="password"
        v-if="form.tenantId === undefined"
      >
        <a-input-password
          v-model="form.password"
          :placeholder="$t('please.input')"
          :maxLength="16"
          autocomplete="new-password"
        />
      </a-form-model-item>
      <a-form-model-item :label="$t('password.confirm')" prop="confirmPassword" v-if="form.tenantId === undefined">
        <a-input-password
          v-model="form.confirmPassword"
          :placeholder="$t('please.input')"
          :maxLength="16"
          autocomplete="new-password"
        />
      </a-form-model-item>
      <a-form-model-item :label="$t('security.tenantPackage.tenantPackage')" prop="tenantPackageId">
        <a-select v-model="form.tenantPackageId" :placeholder="$t('please.select')" :disabled="form.tenantId === 1">
          <a-select-option v-for="(d, index) in tenantPackageSimpleList" :key="index" :value="d.tenantPackageId">
            {{ d.tenantPackageName }}
          </a-select-option>
        </a-select>
      </a-form-model-item>
      <a-form-model-item
        :label="$t('security.tenant.tenant.end.time')"
        prop="tenantTime"
        :help="$t('security.tenant.tenant.end.time.help')"
      >
        <a-date-picker
          style="width: 100%"
          v-model="form.tenantTime"
          valueFormat="YYYY-MM-DD"
          allow-clear
          :disabled="form.tenantId === 1"
        />
      </a-form-model-item>
      <a-form-model-item :label="$t('status')" prop="status">
        <a-radio-group v-model="form.status" button-style="solid" :disabled="form.tenantId === 1">
          <a-radio-button v-for="(d, index) in statusOptions" :key="index" :value="d.dictValue">
            {{ d.dictLabel }}
          </a-radio-button>
        </a-radio-group>
      </a-form-model-item>
      <a-form-model-item :label="$t('security.tenant.tenant.description')" prop="remark">
        <a-input v-model="form.remark" :placeholder="$t('please.input.content')" type="textarea" allow-clear />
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
import { getTenant, addTenant, updateTenant } from '@/api/system/tenant'
import { getTenantPackageSimpleList } from '@/api/system/tenantPackage'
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
    const validateNewPass = (rule, value, callback) => {
      if (value === '') {
        callback(new Error(this.$t('please.input.password.new')))
      } else if (
        !/((^(?=.*[a-z])(?=.*[A-Z])(?=.*\W)[\da-zA-Z\W]{8,16}$)|(^(?=.*\d)(?=.*[A-Z])(?=.*\W)[\da-zA-Z\W]{8,16}$)|(^(?=.*\d)(?=.*[a-z])(?=.*\W)[\da-zA-Z\W]{8,16}$)|(^(?=.*\d)(?=.*[a-z])(?=.*[A-Z])[\da-zA-Z\W]{8,16}$))/.test(
          value
        )
      ) {
        callback(new Error(this.$t('password.length.limit')))
      } else {
        if (this.form.confirmPassword !== '') {
          this.$refs.form.validateField('confirmPassword')
        }
        callback()
      }
    }
    const validateConfirmPass = (rule, value, callback) => {
      if (value === '') {
        callback(new Error(this.$t('please.input.password.new.again.confirm')))
      } else if (value !== this.form.password) {
        callback(new Error(this.$t('password.inconsistent')))
      } else {
        callback()
      }
    }
    return {
      submitLoading: false,
      formTitle: '',
      // 表单参数
      form: {
        tenantId: null,
        tenantName: null,
        userName: null,
        password: undefined,
        confirmPassword: undefined,
        tenantPackageId: null,
        tenantTime: null,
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
      rules: {
        tenantName: [
          {
            required: true,
            message: this.$t('not.empty.suffix', { content: this.$t('security.tenant.tenant.name') }),
            trigger: 'blur'
          }
        ],
        tenantKey: [
          {
            required: true,
            message: this.$t('not.empty.suffix', { content: this.$t('security.tenant.tenant.key') }),
            trigger: 'blur'
          }
        ],
        userName: [
          {
            required: true,
            message: this.$t('not.empty.suffix', { content: this.$t('security.tenant.tenant.admin.username') }),
            trigger: 'blur'
          }
        ],
        password: [{ required: true, validator: validateNewPass, trigger: 'change' }],
        confirmPassword: [{ required: true, validator: validateConfirmPass, trigger: 'change' }],
        tenantPackageId: [
          {
            required: true,
            message: this.$t('not.empty.suffix', { content: this.$t('security.tenantPackage.tenantPackage') }),
            trigger: 'change'
          }
        ]
      },
      // 租户套餐简单列表
      tenantPackageSimpleList: []
    }
  },
  filters: {},
  created() {},
  computed: {},
  watch: {},
  mounted() {},
  methods: {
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
      this.form = {
        tenantName: null,
        userName: null,
        tenantPackageId: null,
        tenantTime: null,
        status: '0',
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null
      }
      getTenantPackageSimpleList().then(response => {
        this.tenantPackageSimpleList = response.data
      })
    },
    /** 新增按钮操作 */
    handleAdd(row) {
      this.reset()
      this.formType = 1
      this.open = true
      this.formTitle = this.$t('add')
    },
    /** 修改按钮操作 */
    handleUpdate(row, ids) {
      this.reset()
      this.formType = 2
      const tenantId = row ? row.tenantId : ids
      getTenant(tenantId).then(response => {
        this.form = response.data
        this.open = true
        this.formTitle = this.$t('modify')
      })
    },
    /** 提交按钮 */
    submitForm: function () {
      this.$refs.form.validate(valid => {
        if (valid) {
          this.submitLoading = true
          if (this.form.tenantId !== undefined && this.form.tenantId !== null) {
            const modifyMessage = this.$t('modify.success')
            updateTenant(this.form)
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
            addTenant(this.form)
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
    }
  }
}
</script>
