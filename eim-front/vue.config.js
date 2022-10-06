// const { defineConfig } = require('@vue/cli-service')
// module.exports = defineConfig({
//   transpileDependencies: true
// })

module.exports = {
	lintOnSave: false,
	pages: {
		index: {
			title: 'ESG 지표관리 시스템 (ESG Index Management)',
			entry: 'src/main.js'
		}
	},
	devServer: {
		// overlay: false,
		proxy: {
			'.sm$': {
				target: 'http://10.90.9.42:8300',
				ws: true
			},
			'.ss$': {
				target: 'http://10.90.9.42:8320',
				ws: true
			},
			'.sp$': {
				target: 'http://10.90.9.42:8310',
				ws: true
			}

			/*
			'/eim': {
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