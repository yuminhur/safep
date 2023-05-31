// vue.config.js
const { defineConfig } = require('@vue/cli-service');
module.exports = defineConfig({
	transpileDependencies: true,
	// publicPath: process.env.NODE_ENV === "production" ? "/" : "/",
	lintOnSave: false,
	pages: {
		index: {
			title: 'ESG 지표관리 시스템 (EIM: ESG Index Management)',
			entry: 'src/main.js',
		},
	},

	// 개발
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
				//target: 'http://localhost:8450',
				//target: 'https://dev_she.dongkuk.com:8450',
				//target: 'https://she.dongkuksteel.com:8450',
				target: 'https://she.dongkuksteel.com:8450',
			},
		},
	},

	// 브라우저 js cache 방지
	filenameHashing: true,
	configureWebpack: (config) => {
		config.output.filename = 'js/[name].[hash].js';
		config.output.chunkFilename = 'js/[name].[hash].js';
	},
});
