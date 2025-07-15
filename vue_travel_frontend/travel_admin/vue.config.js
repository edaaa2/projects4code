module.exports = {
    transpileDependencies: true,
    lintOnSave: false,
    publicPath: '/',
    outputDir: 'dist',
    assetsDir: 'assets',
    devServer: {
        host: '127.0.0.1',
        port: 3000, // 端口
        open: true,
    },
    /* 修改html标题 */
    chainWebpack: config => {
        config.plugin('html')
            .tap(args => {
                args[0].title = "旅游信息推荐系统后台";
                return args;
            })
    },
}
