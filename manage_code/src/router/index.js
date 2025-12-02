	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import jiankangjiaoyu from '@/views/jiankangjiaoyu/list'
	import examquestion from '@/views/exam/examquestion/list'
	import syslog from '@/views/syslog/list'
	import suifangpingjia from '@/views/suifangpingjia/list'
	import storeup from '@/views/storeup/list'
	import yonghu from '@/views/yonghu/list'
	import suifangfangan from '@/views/suifangfangan/list'
	import cunxinxi from '@/views/cunxinxi/list'
	import news from '@/views/news/list'
	import tijianshuju from '@/views/tijianshuju/list'
	import suifangjilu from '@/views/suifangjilu/list'
	import menzhenfuwu from '@/views/menzhenfuwu/list'
	import gaoweirenqun from '@/views/gaoweirenqun/list'
	import exampaper from '@/views/exampaper/list'
    import menu_manage from '@/views/menu_manage/list'
	import cunzuxinxi from '@/views/cunzuxinxi/list'
	import manbingjilu from '@/views/manbingjilu/list'
	import users from '@/views/users/list'
	import yihurenyuan from '@/views/yihurenyuan/list'
	import discussjiankangjiaoyu from '@/views/discussjiankangjiaoyu/list'
	import tongzhixinxi from '@/views/tongzhixinxi/list'
	import popupRemind from '@/views/popupRemind/list'
	import examquestionbank from '@/views/exam/examquestionbank/list'
	import config from '@/views/config/list'
	import exampaperlist from '@/views/exam/exampaperlist/list'
	import examination from '@/views/exam/exampaperlist/examination'
	import examrecord from '@/views/exam/examrecord/list'
	import examfailrecord from '@/views/exam/examfailrecord/list'
	import usersCenter from '@/views/users/center'
	import yihurenyuanRegister from '@/views/yihurenyuan/register'
	import yihurenyuanCenter from '@/views/yihurenyuan/center'

export const routes = [{
		path: '/login',
		name: 'login',
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true
			}
		}, {
			path: '/updatepassword',
			name: '修改密码',
			component: () => import('../views/updatepassword.vue')
		}
		
		,{
			path: '/usersCenter',
			name: '管理员个人中心',
			component: usersCenter
		}
		,{
			path: '/yihurenyuanCenter',
			name: '医护人员个人中心',
			component: yihurenyuanCenter
		}
		,{
			path: '/jiankangjiaoyu',
			name: '健康教育',
			component: jiankangjiaoyu
		}
		,{
			path: '/examquestion',
			name: '试题管理',
			component: examquestion
		}
		,{
			path: '/syslog',
			name: '操作日志',
			component: syslog
		}
		,{
			path: '/suifangpingjia',
			name: '随访评价',
			component: suifangpingjia
		}
		,{
			path: '/storeup',
			name: '我的收藏',
			component: storeup
		}
		,{
			path: '/yonghu',
			name: '用户',
			component: yonghu
		}
		,{
			path: '/suifangfangan',
			name: '随访方案',
			component: suifangfangan
		}
		,{
			path: '/cunxinxi',
			name: '村信息',
			component: cunxinxi
		}
		,{
			path: '/news',
			name: '公告资讯',
			component: news
		}
		,{
			path: '/tijianshuju',
			name: '体检数据',
			component: tijianshuju
		}
		,{
			path: '/suifangjilu',
			name: '随访记录',
			component: suifangjilu
		}
		,{
			path: '/menzhenfuwu',
			name: '门诊服务',
			component: menzhenfuwu
		}
		,{
			path: '/gaoweirenqun',
			name: '高危人群',
			component: gaoweirenqun
		}
		,{
			path: '/exampaper',
			name: '问卷管理',
			component: exampaper
		}
        ,{
            path: '/menu',
            name: '菜单权限管理',
            component: menu_manage
        }
		,{
			path: '/cunzuxinxi',
			name: '村组信息',
			component: cunzuxinxi
		}
		,{
			path: '/manbingjilu',
			name: '慢病记录',
			component: manbingjilu
		}
		,{
			path: '/users',
			name: '管理员',
			component: users
		}
		,{
			path: '/yihurenyuan',
			name: '医护人员',
			component: yihurenyuan
		}
		,{
			path: '/discussjiankangjiaoyu',
			name: '健康教育评论-评论',
			component: discussjiankangjiaoyu
		}
		,{
			path: '/tongzhixinxi',
			name: '通知信息',
			component: tongzhixinxi
		}
		,{
			path: '/popupRemind',
			name: '用药提醒',
			component: popupRemind
		}
		,{
			path: '/examquestionbank',
			name: '试题库管理',
			component: examquestionbank
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		, {
			path: '/exampaperlist',
			name: '考试列表',
			component: exampaperlist
		}, {
			path: '/examrecord',
			name: '考试记录',
			component: examrecord
		}, {
			path: '/examfailrecord',
			name: '错题本',
			component: examfailrecord
		}
		]
	},
	{
		path: '/yihurenyuanRegister',
		name: '医护人员注册',
		component: yihurenyuanRegister
	},
	{
		path: '/examination',
		name: '考试',
		component: examination
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
