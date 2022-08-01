// const { defineConfig } = require('@vue/cli-service')
// module.exports = defineConfig({
//   transpileDependencies: true
// })

module.exports = {
	lintOnSave: false,
	devServer: {
		// overlay: false,
		proxy: {
			'.sh$': {
				target: 'http://127.0.0.1:8300',
				ws: true,
			},
			'.ss$': {
				target: 'http://127.0.0.1:8320',
				ws: true,
			},
			'.sp$': {
				target: 'http://127.0.0.1:8310',
				ws: true,
			}

			/*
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
			*/
		}
	},
}