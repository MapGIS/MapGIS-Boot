<template>
  <page-header-wrapper class="monitor-config-wrapper">
    <a-card :bordered="false">
      <a-form-model
        v-if="configLoaded"
        :labelCol="{ lg: { span: 7 }, sm: { span: 7 } }"
        :wrapperCol="{ lg: { span: 10 }, sm: { span: 17 } }"
        ref="form"
        :model="form"
        :rules="rules"
      >
        <header-title :title="$t('monitor.config.log.email.notification')"></header-title>
        <a-alert type="info" show-icon style="margin-bottom: 16px" :closable="true">
          <div slot="message">
            {{ $t('monitor.config.log.email.notification.refer.to') }}
            <span class="email-config" @click="toEmailConfig">
              {{ $t('security.config.email.config') }}
            </span>
          </div>
        </a-alert>
        <a-form-model-item :label="$t('monitor.config.log.email.notification.level')" prop="logEmailNotification.level">
          <a-select v-model="form.logEmailNotification.level" :placeholder="$t('please.select')">
            <a-select-option v-for="(level, index) in logNotificationLevelOptions" :key="index" :value="level.value">
              {{ level.label }}
            </a-select-option>
          </a-select>
        </a-form-model-item>
        <a-form-model-item
          :label="$t('monitor.config.log.email.notification.frequency')"
          prop="logEmailNotification.frequency"
        >
          <a-select v-model="form.logEmailNotification.frequency" :placeholder="$t('please.select')">
            <a-select-option
              v-for="(frequency, index) in logNotificationFrequencyOptions"
              :key="index"
              :value="frequency.value"
            >
              {{ frequency.label }}
            </a-select-option>
          </a-select>
        </a-form-model-item>
        <a-form-model-item prop="logEmailNotification.emails">
          <span slot="label">
            {{ $t('monitor.config.log.email.notification.emails') }}
            <a-tooltip>
              <template slot="title"> {{ $t('monitor.config.log.email.notification.emails.tip') }} </template>
              <a-icon type="question-circle-o" />
            </a-tooltip>
          </span>
          <a-input
            v-model="form.logEmailNotification.emails"
            :placeholder="$t('please.input')"
            type="textarea"
            allow-clear
          />
        </a-form-model-item>
        <a-form-model-item
          :label="$t('monitor.config.log.email.notification.email.subject')"
          prop="logEmailNotification.subject"
        >
          <a-input v-model="form.logEmailNotification.subject" :placeholder="$t('please.input')" />
        </a-form-model-item>
        <a-form-model-item :wrapper-col="{ lg: { span: 10, offset: 7 }, sm: { span: 17, offset: 7 } }">
          <a-button
            type="primary"
            :loading="submitLoading"
            @click="submit"
            v-hasPermi="['system:config:edit']"
            icon="save"
          >
            {{ $t('save') }}
          </a-button>
        </a-form-model-item>
      </a-form-model>
    </a-card>
  </page-header-wrapper>
</template>

<script>
import merge from 'lodash/merge'
import { getConfigByKey, updateConfig } from '@/api/system/config'
import HeaderTitle from '@/components/HeaderTitle'

function validateMultiEmails(emailString) {
  const emailRegex = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/
  const multipleEmailRegex = /^(?:[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}(?:,(?=[^,])|(?![^,])))+$/

  // 检查是否符合多个电子邮件地址的格式
  if (!multipleEmailRegex.test(emailString.trim())) {
    return false
  }

  // 进一步检查每个单独的电子邮件地址
  // 去除空项
  const emails = emailString.split(',').filter(Boolean)
  // 对每个邮件地址去除首尾空格后再验证
  return emails.every(email => emailRegex.test(email.trim()))
}

const defaultConfigValue = {
  logEmailNotification: {
    level: 'off',
    frequency: 'PT1H',
    emails: '',
    subject: ''
  }
}

export default {
  name: 'LogConfig',
  components: { HeaderTitle },
  data() {
    const validateEmails = (rule, value, callback) => {
      if (value === '') {
        callback(
          new Error(
            this.$t('please.prefix.input', { content: this.$t('security.config.email.stmp.server.sender.email') })
          )
        )
      } else if (!validateMultiEmails(value)) {
        callback(new Error(this.$t('security.config.email.stmp.server.sender.email.invalid')))
      } else {
        callback()
      }
    }
    return {
      configLoaded: false,
      submitLoading: false,
      configInfo: {},
      form: {},
      rules: {
        'logEmailNotification.emails': [
          {
            required: true,
            message: this.$t('please.prefix.input', {
              content: this.$t('monitor.config.log.email.notification.emails')
            }),
            trigger: 'blur'
          },
          { required: true, validator: validateEmails, trigger: ['blur', 'change'] }
        ],
        'logEmailNotification.subject': [
          {
            required: true,
            message: this.$t('please.prefix.input', {
              content: this.$t('monitor.config.log.email.notification.email.subject')
            }),
            trigger: 'blur'
          }
        ]
      },
      logNotificationLevelOptions: [
        {
          label: this.$t('monitor.config.log.email.notification.level.error'),
          value: 'error'
        },
        {
          label: this.$t('monitor.config.log.email.notification.level.warn'),
          value: 'warn'
        },
        {
          label: this.$t('monitor.config.log.email.notification.level.off'),
          value: 'off'
        }
      ],
      logNotificationFrequencyOptions: [
        {
          label: this.$t('monitor.config.log.email.notification.frequency.immediate'),
          value: 'PT0S'
        },
        {
          label: `1${this.$t('monitor.config.log.email.notification.frequency.h.unit')}`,
          value: 'PT1H'
        },
        {
          label: `2${this.$t('monitor.config.log.email.notification.frequency.h.unit')}`,
          value: 'PT2H'
        },
        {
          label: `2${this.$t('monitor.config.log.email.notification.frequency.h.unit')}`,
          value: 'PT3H'
        },
        {
          label: `6${this.$t('monitor.config.log.email.notification.frequency.h.unit')}`,
          value: 'PT6H'
        },
        {
          label: `12${this.$t('monitor.config.log.email.notification.frequency.h.unit')}`,
          value: 'PT12H'
        },
        {
          label: `24${this.$t('monitor.config.log.email.notification.frequency.h.unit')}`,
          value: 'PT24H'
        }
      ]
    }
  },
  async mounted() {
    const configInfoResult = await getConfigByKey('monitor')
    this.configInfo = configInfoResult.data
    const configValue = merge(defaultConfigValue, this.configInfo && JSON.parse(this.configInfo.configValue || '{}'))

    this.form = Object.assign({}, this.form, { ...configValue })

    this.configLoaded = true
  },
  methods: {
    toEmailConfig() {
      this.$router.push({
        path: '/security/securityConfig',
        query: {
          activeName: 'email'
        }
      })
    },
    submit() {
      this.$refs.form.validate(valid => {
        if (valid) {
          this.submitLoading = true
          this.configInfo.configValue = JSON.stringify({ ...this.form })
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

      this.$emit('ok')
    }
  }
}
</script>

<style lang="less" scoped>
.monitor-config-wrapper {
  .email-config {
    cursor: pointer;
    margin-left: 8px;
    color: @primary-color;
  }
}
</style>
