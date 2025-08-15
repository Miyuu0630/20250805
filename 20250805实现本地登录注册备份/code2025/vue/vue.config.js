module.exports = {
  devServer: {
    proxy: {
      '/user': {
        target: 'http://localhost:9999',
        changeOrigin: true
      }
    }
  }
}
