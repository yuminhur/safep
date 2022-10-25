// const { defineConfig } = require('@vue/cli-service')
// module.exports = defineConfig({
//   transpileDependencies: true
// })

module.exports = {
	// publicPath: '/eim/',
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
			'.eim$': {
				target: 'http://10.90.9.132:8450',
			},
		},
	},
};
