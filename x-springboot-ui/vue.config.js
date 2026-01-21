const url = 'http://127.0.0.1:8081'
module.exports = {
	publicPath: './',
	outputDir: 'dist',
	assetsDir: 'static',
	productionSourceMap: false,
	lintOnSave: false,
	devServer: {
		open: false, // 自动打开浏览器
		port: 9999, // 前台代理端口号
		https: false, // https： {type: Booleam}
		hotOnly: false, // 热更新
		proxy: {
			// 设置代理
			'/': {
				target: url,
				ws: false,
				secure: false,
				changeOrigin: true,
				pathRewrite: {
					'^/': '',
				},
			},
		},
	},
	chainWebpack(config) {
		// 移除打包后 index.html 所有打包好的文件都预加载行为
		config.plugins.delete('preload');
		config.plugins.delete('prefetch');
		// 为fast-png模块添加babel转译规则
		config.module
			.rule('fast-png')
			.test(/\.js$/)
			.include.add(/node_modules\/fast-png/)
			.end()
			.use('babel-loader')
			.loader('babel-loader')
			.options({
				presets: ['@babel/preset-env']
			})
			.end();
	},
	css: {
		extract: { ignoreOrder: true },
	},

};
