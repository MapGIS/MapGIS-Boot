<template>
  <a-form-model
    v-if="configLoaded"
    :labelCol="{ lg: { span: 7 }, sm: { span: 7 } }"
    :wrapperCol="{ lg: { span: 10 }, sm: { span: 17 } }"
    ref="form"
    :model="form"
    :rules="rules"
  >
    <header-title :title="$t('security.config.email.smtp.server.config')"></header-title>
    <a-form-model-item prop="host">
      <span slot="label">
        {{ $t('security.config.email.stmp.server.host') }}
        <a-tooltip>
          <template slot="title"> {{ $t('security.config.email.stmp.server.host.tip') }} </template>
          <a-icon type="question-circle-o" />
        </a-tooltip>
      </span>
      <a-input v-model="form.host" :placeholder="$t('please.input')" @change="handleConfigChange" />
    </a-form-model-item>
    <a-form-model-item prop="port">
      <span slot="label">
        {{ $t('security.config.email.stmp.server.port') }}
        <a-tooltip>
          <template slot="title"> {{ $t('security.config.email.stmp.server.port.tip') }} </template>
          <a-icon type="question-circle-o" />
        </a-tooltip>
      </span>
      <a-input v-model="form.port" :placeholder="$t('please.input')" @change="handleConfigChange" />
    </a-form-model-item>
    <a-form-model-item :label="$t('security.config.email.stmp.server.secure.connection')" prop="secureConnection">
      <a-select v-model="form.secureConnection" :placeholder="$t('please.select')" @change="handleConfigChange">
        <a-select-option v-for="(connection, index) in secureConnectionOptions" :key="index" :value="connection.value">
          {{ connection.name }}
        </a-select-option>
      </a-select>
    </a-form-model-item>
    <a-form-model-item :label="$t('security.config.email.stmp.server.sender.email')" prop="senderEmail">
      <a-input v-model="form.senderEmail" :placeholder="$t('please.input')" @change="handleConfigChange" />
    </a-form-model-item>
    <a-form-model-item :label="$t('security.config.email.stmp.server.sender.name')" prop="senderName">
      <a-input v-model="form.senderName" :placeholder="$t('please.input')" @change="handleConfigChange" />
    </a-form-model-item>
    <a-form-model-item :label="$t('security.config.email.stmp.server.username')" prop="username">
      <a-input v-model="form.username" :placeholder="$t('please.input')" @change="handleConfigChange" />
    </a-form-model-item>
    <a-form-model-item prop="password">
      <span slot="label">
        {{ $t('security.config.email.stmp.server.password') }}
        <a-tooltip>
          <template slot="title"> {{ $t('security.config.email.stmp.server.password.tip') }} </template>
          <a-icon type="question-circle-o" />
        </a-tooltip>
      </span>
      <a-input-password
        v-model="form.password"
        autocomplete="new-password"
        :placeholder="$t('please.input')"
        @change="handleConfigChange"
      />
    </a-form-model-item>
    <a-form-model-item :wrapper-col="{ lg: { span: 10, offset: 7 }, sm: { span: 17, offset: 7 } }">
      <a-button
        type="primary"
        :loading="checkLoading"
        @click="check"
        v-hasPermi="['system:config:edit']"
        icon="check-circle"
        style="margin-right: 16px"
      >
        {{ $t('security.config.email.stmp.server.check') }}
      </a-button>
      <a-button
        type="primary"
        :disabled="!checkSuccess"
        :loading="submitLoading"
        @click="submit"
        v-hasPermi="['system:config:edit']"
        icon="save"
      >
        {{ $t('save') }}
      </a-button>
    </a-form-model-item>
  </a-form-model>
</template>

<script>
import merge from 'lodash/merge'
import { getConfigByKey, updateConfig, emailValid } from '@/api/system/config'
import HeaderTitle from '@/components/HeaderTitle'

const defaultConfigValue = {
  smtpServer: {
    host: '',
    port: '',
    secureConnection: 'NONE',
    senderEmail: '',
    senderName: '',
    username: '',
    password: ''
  }
}
export default {
  name: 'MailConfig',
  components: { HeaderTitle },
  data() {
    const validateEmail = (rule, value, callback) => {
      if (value === '') {
        callback(
          new Error(
            this.$t('please.prefix.input', { content: this.$t('security.config.email.stmp.server.sender.email') })
          )
        )
      } else if (
        !/^(([^<>()[\]\\.,;:\s@"]+(\.[^<>()[\]\\.,;:\s@"]+)*)|(".+"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/.test(
          value
        )
      ) {
        callback(new Error(this.$t('security.config.email.stmp.server.sender.email.invalid')))
      } else {
        callback()
      }
    }
    const validatePort = (rule, value, callback) => {
      if (value === '') {
        callback(
          new Error(this.$t('please.prefix.input', { content: this.$t('security.config.email.stmp.server.port') }))
        )
      } else if (!/^\d+$/.test(value)) {
        callback(new Error(this.$t('security.config.email.stmp.server.sender.port.invalid')))
      } else {
        // 检查端口号范围
        const portNumber = parseInt(value, 10)
        if (portNumber < 0 || portNumber > 65535) {
          callback(new Error(this.$t('security.config.email.stmp.server.sender.port.invalid')))
        }
        callback()
      }
    }
    return {
      configLoaded: false,
      submitLoading: false,
      configInfo: {},
      form: {},
      rules: {
        host: [
          {
            required: true,
            message: this.$t('please.prefix.input', {
              content: this.$t('security.config.email.stmp.server.host')
            }),
            trigger: 'blur'
          }
        ],
        port: [
          {
            required: true,
            message: this.$t('please.prefix.input', {
              content: this.$t('security.config.email.stmp.server.port')
            }),
            trigger: 'blur'
          },
          { required: true, validator: validatePort, trigger: ['blur', 'change'] }
        ],
        senderEmail: [
          {
            required: true,
            message: this.$t('please.prefix.input', {
              content: this.$t('security.config.email.stmp.server.sender.email')
            }),
            trigger: 'blur'
          },
          { required: true, validator: validateEmail, trigger: ['blur', 'change'] }
        ],
        username: [
          {
            required: true,
            message: this.$t('please.prefix.input', {
              content: this.$t('security.config.email.stmp.server.username')
            }),
            trigger: 'blur'
          }
        ],
        password: [
          {
            required: true,
            message: this.$t('please.prefix.input', {
              content: this.$t('security.config.email.stmp.server.password')
            }),
            trigger: 'blur'
          }
        ]
      },
      secureConnectionOptions: [
        {
          name: this.$t('security.config.email.stmp.server.secure.connection.none'),
          value: 'NONE'
        },
        {
          name: this.$t('security.config.email.stmp.server.secure.connection.ssl'),
          value: 'SSL'
        },
        {
          name: this.$t('security.config.email.stmp.server.secure.connection.starttls'),
          value: 'STARTTLS'
        }
      ],
      checkLoading: false,
      checkSuccess: false
    }
  },
  async mounted() {
    const configInfoResult = await getConfigByKey('security.email')
    this.configInfo = configInfoResult.data
    const configValue = merge(defaultConfigValue, this.configInfo && JSON.parse(this.configInfo.configValue || '{}'))

    this.form = Object.assign({}, this.form, configValue.smtpServer)

    this.configLoaded = true
  },
  methods: {
    handleConfigChange() {
      this.checkSuccess = false
    },
    check() {
      this.$refs.form.validate(valid => {
        if (valid) {
          this.checkLoading = true
          this.configInfo.configValue = JSON.stringify({ smtpServer: { ...this.form } })
          const checkMessage = this.$t('security.config.email.stmp.server.check.success')
          emailValid(this.configInfo)
            .then(response => {
              this.checkSuccess = true
              this.$message.success(checkMessage, 3)
            })
            .catch(() => {
              this.checkSuccess = false
            })
            .finally(() => {
              this.checkLoading = false
            })
        }
      })
    },
    submit() {
      this.$refs.form.validate(valid => {
        if (valid) {
          this.submitLoading = true
          this.configInfo.configValue = JSON.stringify({ smtpServer: { ...this.form } })
          const settingMessage = this.$t('setting.success')
          updateConfig(this.configInfo)
            .then(response => {
              this.$message.success(settingMessage, 3)
            })
            .finally(() => {
              this.submitLoading = false
            })
        } else {
          return false
        }
      })
    }
  }
}
</script>

<style></style>
