// const { defineConfig } = require('@vue/cli-service')
// module.exports = defineConfig({
//   transpileDependencies: true
// })

module.exports = {
	publicPath: '/eim/',
	lintOnSave: false,
	pages: {
		index: {
			title: 'ESG 지표관리 시스템 (EIM: ESG Index Management)',
			entry: 'src/main.js',
		},
	},
	devServer: {
		client: {
			// eslint 검사 오류 시 오버레이로 덮기
			overlay: {
				errors: false,
				warnings: false,
			},
		},
		port: process.env.VUE_APP_PORT || 80,
		proxy: {
			'.sm$': {
				target: 'http://localhost:8300',
				ws: true,
			},
			'.ss$': {
				target: 'http://localhost:8320',
				ws: true,
			},
			'.sp$': {
				target: 'http://localhost:8310',
				ws: true,
			},
			// '.sm$': {
			// 	target: 'http://10.90.9.42:8300',
			// 	ws: true,
			// },
			// '.ss$': {
			// 	target: 'http://10.90.9.42:8320',
			// 	ws: true,
			// },
			// '.sp$': {
			// 	target: 'http://10.90.9.42:8310',
			// 	ws: true,
			// },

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
		},
	},
};
