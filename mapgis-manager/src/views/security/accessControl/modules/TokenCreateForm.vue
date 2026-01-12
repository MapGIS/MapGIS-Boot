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
      <a-form-model-item v-if="form.serviceTokenId == undefined" :label="$t('username')" prop="userName">
        <a-input v-model="form.userName" :placeholder="$t('please.prefix.input', { content: $t('username') })" />
      </a-form-model-item>
      <a-form-model-item v-if="form.serviceTokenId == undefined" :label="$t('sk')" prop="password">
        <a-input-password
          v-model="form.password"
          :placeholder="$t('please.prefix.input', { content: $t('sk') })"
          :maxLength="16"
          autocomplete="new-password"
        />
      </a-form-model-item>
      <a-form-model-item :label="$t('security.accessControl.token.limit.type')" prop="limitType">
        <a-select v-model="form.limitType" @change="handleLimitTypeChange">
          <a-select-option v-for="item in limitTypeOptions" :key="item.name" :value="item.value">
            {{ item.name }}
          </a-select-option>
        </a-select>
      </a-form-model-item>
      <a-form-model-item
        v-if="form.limitType == 2"
        :label="$t('security.accessControl.token.client.ip')"
        prop="limitInfo"
      >
        <a-input v-model="form.limitInfo" :placeholder="$t('security.accessControl.token.client.ip.tip')" />
      </a-form-model-item>
      <a-form-model-item
        v-if="form.limitType == 3"
        :label="$t('security.accessControl.token.web.context')"
        prop="limitInfo"
      >
        <a-input v-model="form.limitInfo" :placeholder="$t('security.accessControl.token.referer.tip')" />
      </a-form-model-item>
      <a-form-model-item :label="$t('security.accessControl.token.duration')" prop="duration">
        <a-select v-model="form.duration">
          <a-select-option v-for="item in 11" :key="'delayMonth' + item" :value="item * 30">
            {{ item + $t('security.accessControl.token.month') }}
          </a-select-option>
          <a-select-option v-for="item in 3" :key="'delayYear' + item" :value="item * 365">
            {{ item + $t('security.accessControl.token.year') }}
          </a-select-option>
          <a-select-option :value="0">
            {{ $t('security.tenant.tenant.end.time.forever') }}
          </a-select-option>
        </a-select>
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
import { getToken, addToken, updateToken } from '@/api/system/token'
import { formMixin } from '@/store/form-mixin'
import { validMultipleIP, validMultipleReferer } from '@/utils/validate'

export default {
  name: 'CreateForm',
  mixins: [formMixin],
  props: {},
  components: {},
  data() {
    const validateNewPass = (rule, value, callback) => {
      if (value === '') {
        callback(new Error(this.$t('please.input.sk.new')))
      } else if (
        !/((^(?=.*[a-z])(?=.*[A-Z])(?=.*\W)[\da-zA-Z\W]{8,16}$)|(^(?=.*\d)(?=.*[A-Z])(?=.*\W)[\da-zA-Z\W]{8,16}$)|(^(?=.*\d)(?=.*[a-z])(?=.*\W)[\da-zA-Z\W]{8,16}$)|(^(?=.*\d)(?=.*[a-z])(?=.*[A-Z])[\da-zA-Z\W]{8,16}$))/.test(
          value
        )
      ) {
        callback(new Error(this.$t('sk.length.limit')))
      } else {
        if (this.form.confirmPassword !== '') {
          this.$refs.form.validateField('confirmPassword')
        }
        callback()
      }
    }

    // 验证限制信息格式
    const validateLimitInfo = (rule, value, callback) => {
      if (!value) {
        callback()
        return
      }

      // 根据限制类型进行不同的验证
      if (this.form.limitType === 2) {
        // 多个IP地址验证（用逗号分割）
        if (!validMultipleIP(value)) {
          callback(new Error(this.$t('security.accessControl.rule.ip.format.error')))
          return
        }
      } else if (this.form.limitType === 3) {
        // 多个Referer URL验证（用逗号分割）
        if (!validMultipleReferer(value)) {
          callback(new Error(this.$t('security.accessControl.rule.referer.format.error')))
          return
        }
      }

      callback()
    }
    return {
      submitLoading: false,
      formTitle: '',
      // 表单参数
      form: {
        serviceTokenId: null,
        userName: null,
        password: null,
        limitType: 1,
        limitInfo: null,
        duration: 30
      },
      // 1增加,2修改
      formType: 1,
      open: false,
      rules: {
        userName: [
          { required: true, message: this.$t('not.empty.suffix', { content: this.$t('username') }), trigger: 'blur' }
        ],
        password: [{ required: true, validator: validateNewPass, trigger: 'change' }],
        limitInfo: [
          {
            required: true,
            message: this.$t('not.empty.suffix', { content: this.$t('security.accessControl.token.limit.info') }),
            trigger: 'blur'
          },
          {
            validator: validateLimitInfo,
            trigger: 'blur'
          }
        ],
        duration: [
          {
            required: true,
            message: this.$t('not.empty.suffix', { content: this.$t('security.accessControl.token.duration') }),
            trigger: 'blur'
          }
        ]
      },
      limitTypeOptions: [
        { name: this.$t('security.accessControl.token'), value: 1 },
        { name: this.$t('security.accessControl.token.ip'), value: 2 },
        { name: this.$t('security.accessControl.token.referer'), value: 3 }
      ]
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
        serviceTokenId: null,
        userName: null,
        password: null,
        limitType: 1,
        limitInfo: null,
        duration: 30
      }
    },
    handleLimitTypeChange(value) {
      this.form.limitInfo = null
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
      const serviceTokenId = row ? row.serviceTokenId : ids
      getToken(serviceTokenId).then(response => {
        this.form = {
          serviceTokenId: response.data.serviceTokenId,
          limitType: response.data.limitType,
          limitInfo: response.data.limitInfo,
          duration: parseInt(response.data.duration)
        }
        this.open = true
        this.formTitle = this.$t('modify')
      })
    },
    /** 提交按钮 */
    submitForm: function () {
      this.$refs.form.validate(valid => {
        if (valid) {
          this.submitLoading = true
          if (this.form.serviceTokenId !== undefined && this.form.serviceTokenId !== null) {
            const modifyMessage = this.$t('modify.success')
            updateToken(this.form)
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
            addToken(this.form)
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
