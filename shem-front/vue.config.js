module.exports = {
	outputDir: 'dist',
	assetsDir: 'dist/',
	indexPath: 'index.html',
	lintOnSave: false,
	pages: {
		index: {
			title: '안전환경 플랫폼',
			entry: 'src/main.js'
		}
	},
	devServer: {
		proxy: {
			'.sm$': {
				target: 'https://dev_she.dongkuk.com/',
				ws: true,
				changeOrigin: true
			},
			'.ss$': {
				target: 'https://dev_she.dongkuk.com/',
				ws: true,
				changeOrigin: true
			},
			'.sp$': {
				target: 'https://dev_she.dongkuk.com/',
				ws: true,
				changeOrigin: true
			}
		}
	}
}