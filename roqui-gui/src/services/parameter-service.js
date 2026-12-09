import http from '@/services/http'

const parameterService = {}

parameterService.getBaseDirectory = async () => {
  return await http.get('/roqui/v1/parameter/base/directory')
}

parameterService.setBaseDirectory = async (baseDirectory) => {
  return await http.post('/roqui/v1/parameter/base/directory', {
    baseDirectory,
  })
}

parameterService.getApiKey = async () => {
  return await http.get('/roqui/v1/parameter/api/key')
}

parameterService.setApiKey = async (apiKey) => {
  return await http.post('/roqui/v1/parameter/api/key', {
    name: 'X-API-KEY',
    value: apiKey,
  })
}

parameterService.getLogoJpeg = async () => {
  const config = {
    responseType: 'blob',
  }
  return await http.get('/roqui/v1/resource/logo/jpeg', config)
}

parameterService.uploadLogoJpeg = async (formData) => {
  return await http.post('/roqui/v1/resource/logo/jpeg/load', formData)
}

parameterService.uploadLogoPng = async (formData) => {
  return await http.post('/roqui/v1/resource/logo/png/load', formData)
}

parameterService.uploadEmailTemplateHtml = async (formData) => {
  return await http.post('/roqui/v1/resource/template/html/load', formData)
}

parameterService.getResource = async (name) => {
  return await http.get(`/roqui/v1/resource/name?name=${name}`)
}

export default parameterService
