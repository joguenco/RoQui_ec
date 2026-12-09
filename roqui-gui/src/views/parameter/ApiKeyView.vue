<template>
  <AppHeader />
  <AppNotification
    :type="notification.type"
    :message="notification.message"
    v-if="showNotification"
  />
  <article class="message is-info m-6">
    <div class="message-header">
      <p>X-API-KEY</p>
    </div>
    <div class="message-body">
      <p>
        Se debe enviar en la cabecera HTTP <strong>X-API-KEY</strong> para autorizar los
        comprobantes electrónicos.
      </p>
      <div class="field has-addons mt-3">
        <div class="control is-expanded">
          <input
            class="input is-primary"
            :type="showApiKey ? 'text' : 'password'"
            :value="apiKey"
            placeholder="No configurada"
            readonly
            ref="apiKey"
          />
        </div>
      </div>
      <div class="buttons mt-3">
        <button class="button is-primary" @click="save">Guardar</button>
        <button class="button is-info" @click="toggleApiKey">
          {{ showApiKey ? 'Ocultar' : 'Mostrar' }}
        </button>
        <button class="button is-warning" @click="generate">Generar</button>
        <button class="button is-link" :disabled="!apiKey" @click="copyApiKey">Copiar</button>
      </div>
    </div>
  </article>
</template>
<script>
import { useAuth } from '@/composables/useAuth'
import parameterService from '@/services/parameter-service'
import AppNotification from '@/components/shared/AppNotification.vue'
import AppHeader from '@/components/layout/AppHeader.vue'

export default {
  setup() {
    const { isAdmin } = useAuth()
    return { isAdmin }
  },

  components: {
    AppHeader,
    AppNotification,
  },

  data: () => ({
    apiKey: '',
    showApiKey: false,
    notification: {
      message: '',
      type: 'is-link',
    },
    showNotification: false,
  }),

  beforeMount() {
    if (!this.isAdmin) {
      this.$router.push('/')
    }
  },

  mounted() {
    this.getApiKey()
  },

  watch: {
    showNotification() {
      if (this.showNotification) {
        setTimeout(() => {
          this.showNotification = false
        }, 3600)
      }
    },
  },

  methods: {
    getApiKey() {
      parameterService
        .getApiKey()
        .then((response) => {
          this.apiKey = response.data?.value ?? ''
        })
        .catch((error) => {
          this.notification.message =
            error.response?.data?.message ?? 'Error al obtener la X-API-KEY'
          this.notification.type = 'is-danger'
          this.showNotification = true
        })
    },

    toggleApiKey() {
      this.showApiKey = !this.showApiKey
    },

    copyApiKey() {
      navigator.clipboard
        .writeText(this.apiKey)
        .then(() => {
          this.notification.message = 'X-API-KEY copiada al portapapeles'
          this.notification.type = 'is-success'
          this.showNotification = true
        })
        .catch(() => {
          this.notification.message = 'No se pudo copiar la X-API-KEY'
          this.notification.type = 'is-danger'
          this.showNotification = true
        })
    },

    generate() {
      const alphabet = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789'
      const limit = 256 - (256 % alphabet.length)
      let randomPart = ''

      while (randomPart.length < 64) {
        const bytes = crypto.getRandomValues(new Uint8Array(64))
        for (const byte of bytes) {
          if (byte < limit) {
            randomPart += alphabet[byte % alphabet.length]
            if (randomPart.length === 64) break
          }
        }
      }

      this.apiKey = `api_${randomPart}`
      this.showApiKey = true
    },

    save() {
      if (!this.apiKey) {
        this.notification.message = 'La X-API-KEY no puede estar vacía'
        this.notification.type = 'is-danger'
        this.showNotification = true
        return
      }

      parameterService
        .setApiKey(this.apiKey)
        .then((response) => {
          if (response.status === 200) {
            this.notification.message = 'X-API-KEY guardada con éxito'
            this.notification.type = 'is-success'
            this.showNotification = true
            this.getApiKey()
          }
        })
        .catch((error) => {
          const data = error.response?.data
          this.notification.message =
            typeof data === 'string' ? data : (data?.message ?? 'Error al guardar la X-API-KEY')
          this.notification.type = 'is-danger'
          this.showNotification = true
        })
    },
  },
}
</script>
