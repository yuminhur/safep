// const { defineConfig } = require('@vue/cli-service')
// module.exports = defineConfig({
//   transpileDependencies: true
// })

module.exports = {
	lintOnSave: false,
	devServer: {
		// overlay: false,
		proxy: {
			// '.ab$': {
			// 	target: 'http://127.0.0.1:8310',
			// 	ws: true,
			// 	changeOrigin: true
			// }
			'/shem': {
				target: 'http://127.0.0.1:8300',
				ws: true,
				// changeOrigin: true
			},
			'/ses': {
				target: 'http://127.0.0.1:8320',
				ws: true,
				// changeOrigin: true
			},
			'/sps': {
				target: 'http://127.0.0.1:8310',
				ws: true,
				// changeOrigin: true
			},
		}
	},
}