module.exports = {
	outputDir: 'dist',
	assetsDir: 'assets',
	indexPath: 'index.html',
	lintOnSave: false,
	pages: {
		index: {
			title: '안전환경 플랫폼',
			entry: 'src/main.js',
		},
	},
	devServer: {
		proxy: {
			'.sm$': {
				//target: 'https://dev_she.dongkuk.com/',
				//target: 'http://127.0.0.1:8300/',
				target: 'https://she.dongkuksteel.com/',
				ws: true,
				changeOrigin: true,
			},
			'.ss$': {
				//target: 'https://dev_she.dongkuk.com/',
				 // target: 'http://127.0.0.1:8320/',
				target: 'https://she.dongkuksteel.com/',
				ws: true,
				changeOrigin: true,
			},
			'.sp$': {
				//target: 'https://dev_she.dongkuk.com/',
				 // target: 'http://127.0.0.1:8310/',
				target: 'https://she.dongkuksteel.com/',
				ws: true,
				changeOrigin: true,
			},
		},
	},
	// 브라우저 js cache 방지
	filenameHashing: true,
	configureWebpack: (config) => {
		config.output.filename = 'js/[name].[hash].js';
		config.output.chunkFilename = 'js/[name].[hash].js';
	},
};
