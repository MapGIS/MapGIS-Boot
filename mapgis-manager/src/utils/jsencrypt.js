import JSEncrypt from 'jsencrypt/bin/jsencrypt.min'

// 密钥对生成 http://web.chacuo.net/netrsakeypair

const publicKey =
  'MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAzf11KYZfKGbGUgjfkqMv\n' +
  'hsOXIoVKTGMNjTUY7GRLzD/QuQ2DoC4I0KH66bByV7djXH8zQyaNnKb7cycdpcCm\n' +
  'pRTHmloOdch2kz8QU8PPWs8Uckge3le3c6iPCGvPUjEJA2CavvMd1ZJ6i6f7nKBW\n' +
  'QHOm6OClJjJ4/7aNx5xaheZ0BZzw6Ws39L+KTco03j2h6Kf89AHM+5hHugMo7Eh5\n' +
  'jGQEtmay4t1BDjCgm3LmfJ4HMvld8sJ4nFvyWd9ShBcWw+nONRMLdLcOgPGRwyUn\n' +
  'El5RDdrvHvGhnyDwx2aUzP7kuZ8r7/Xg0vo1Z9iFUXCfffCN3LH0d/4vae5m1KZ7\n' +
  '5wIDAQAB'

// 前端不存储私钥，所以记住密码功能记住的密码无法在前端解密，请自己把握要么关闭该功能，要么在前端存储私钥
const privateKey = ''

// 加密
export function encrypt(txt) {
  const encryptor = new JSEncrypt()
  // 设置公钥
  encryptor.setPublicKey(publicKey)
  // 对数据进行加密
  return encryptor.encrypt(txt)
}

// 解密
export function decrypt(txt) {
  const encryptor = new JSEncrypt()
  // 设置私钥
  encryptor.setPrivateKey(privateKey)
  // 对数据进行解密
  return encryptor.decrypt(txt)
}
