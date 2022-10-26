module.exports = {
	outputDir: 'dist',
	assetsDir: 'dist/dist',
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
				target: 'http://127.0.0.1:8300',
				ws: true,
				changeOrigin: true
			},
			'.ss$': {
				target: 'http://127.0.0.1:8320',
				ws: true,
				changeOrigin: true
			},
			'.sp$': {
				target: 'http://127.0.0.1:8310',
				ws: true,
				changeOrigin: true
			}
		}
	}
}