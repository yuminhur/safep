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
				target: 'http://10.90.9.42:8300',
				ws: true,
				changeOrigin: true
			},
			'.ss$': {
				target: 'http://10.90.9.42:8300',
				ws: true,
				changeOrigin: true
			},
			'.sp$': {
				target: 'http://10.90.9.42:8300',
				ws: true,
				changeOrigin: true
			}
		}
	}
}