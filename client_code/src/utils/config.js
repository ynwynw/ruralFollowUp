const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '医护人员',
					icon: 'icon-user6',
					child:[

						{
							name:'医护人员',
                            url:'/index/yihurenyuanList'

						},
					]
				},
				{
					name: '健康教育',
					icon: 'icon-common49',
					child:[

						{
							name:'健康教育',
                            url:'/index/jiankangjiaoyuList'

						},
					]
				},
				{
					name: '问卷',
					icon: 'icon-common10',
					child:[

						{
							name:'问卷列表',
                            url:'/index/exampaperList'

						},
					]
				},
				{
					name: '公告资讯',
					icon: 'icon-common43',
					child:[

						{
							name:'公告资讯',
                            url:'/index/newsList'

						},
					]
				},
			]
        }
    },
    getProjectName(){
        return {
            projectName: `农村社区随访管理系统`
        } 
    }
}
export default config
