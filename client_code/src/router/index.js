import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import newsList from '@/views/pages/news/list'
import syslogList from '@/views/pages/syslog/list'
import syslogDetail from '@/views/pages/syslog/formModel'
import syslogAdd from '@/views/pages/syslog/formAdd'
import yonghuList from '@/views/pages/yonghu/list'
import yonghuDetail from '@/views/pages/yonghu/formModel'
import yonghuAdd from '@/views/pages/yonghu/formAdd'
import yonghuRegister from '@/views/pages/yonghu/register'
import yonghuCenter from '@/views/pages/yonghu/center'
import yihurenyuanList from '@/views/pages/yihurenyuan/list'
import yihurenyuanDetail from '@/views/pages/yihurenyuan/formModel'
import yihurenyuanAdd from '@/views/pages/yihurenyuan/formAdd'
import cunxinxiList from '@/views/pages/cunxinxi/list'
import cunxinxiDetail from '@/views/pages/cunxinxi/formModel'
import cunxinxiAdd from '@/views/pages/cunxinxi/formAdd'
import cunzuxinxiList from '@/views/pages/cunzuxinxi/list'
import cunzuxinxiDetail from '@/views/pages/cunzuxinxi/formModel'
import cunzuxinxiAdd from '@/views/pages/cunzuxinxi/formAdd'
import manbingjiluList from '@/views/pages/manbingjilu/list'
import manbingjiluDetail from '@/views/pages/manbingjilu/formModel'
import manbingjiluAdd from '@/views/pages/manbingjilu/formAdd'
import popupRemindList from '@/views/pages/popupRemind/list'
import popupRemindDetail from '@/views/pages/popupRemind/formModel'
import popupRemindAdd from '@/views/pages/popupRemind/formAdd'
import storeupList from '@/views/pages/storeup/list'
import suifangfanganList from '@/views/pages/suifangfangan/list'
import suifangfanganDetail from '@/views/pages/suifangfangan/formModel'
import suifangfanganAdd from '@/views/pages/suifangfangan/formAdd'
import suifangjiluList from '@/views/pages/suifangjilu/list'
import suifangjiluDetail from '@/views/pages/suifangjilu/formModel'
import suifangjiluAdd from '@/views/pages/suifangjilu/formAdd'
import gaoweirenqunList from '@/views/pages/gaoweirenqun/list'
import gaoweirenqunDetail from '@/views/pages/gaoweirenqun/formModel'
import gaoweirenqunAdd from '@/views/pages/gaoweirenqun/formAdd'
import menzhenfuwuList from '@/views/pages/menzhenfuwu/list'
import menzhenfuwuDetail from '@/views/pages/menzhenfuwu/formModel'
import menzhenfuwuAdd from '@/views/pages/menzhenfuwu/formAdd'
import tijianshujuList from '@/views/pages/tijianshuju/list'
import tijianshujuDetail from '@/views/pages/tijianshuju/formModel'
import tijianshujuAdd from '@/views/pages/tijianshuju/formAdd'
import suifangpingjiaList from '@/views/pages/suifangpingjia/list'
import suifangpingjiaDetail from '@/views/pages/suifangpingjia/formModel'
import suifangpingjiaAdd from '@/views/pages/suifangpingjia/formAdd'
import jiankangjiaoyuList from '@/views/pages/jiankangjiaoyu/list'
import jiankangjiaoyuDetail from '@/views/pages/jiankangjiaoyu/formModel'
import jiankangjiaoyuAdd from '@/views/pages/jiankangjiaoyu/formAdd'
import chatMessageList from '@/views/pages/chatMessage/list'
import chatMessageDetail from '@/views/pages/chatMessage/formModel'
import chatMessageAdd from '@/views/pages/chatMessage/formAdd'
import chatFriendList from '@/views/pages/chatFriend/list'
import chatFriendDetail from '@/views/pages/chatFriend/formModel'
import chatFriendAdd from '@/views/pages/chatFriend/formAdd'
import tongzhixinxiList from '@/views/pages/tongzhixinxi/list'
import tongzhixinxiDetail from '@/views/pages/tongzhixinxi/formModel'
import tongzhixinxiAdd from '@/views/pages/tongzhixinxi/formAdd'
import exampaperList from '@/views/pages/exam/exampaperList'
import examination from '@/views/pages/exam/examination'
import examrecordList from '@/views/pages/exam/examrecordList'
import examfailrecord from '@/views/pages/exam/examfailrecord'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'newsList',
			component: newsList
		}
		, {
			path: 'syslogList',
			component: syslogList
		}, {
			path: 'syslogDetail',
			component: syslogDetail
		}, {
			path: 'syslogAdd',
			component: syslogAdd
		}
		, {
			path: 'yonghuList',
			component: yonghuList
		}, {
			path: 'yonghuDetail',
			component: yonghuDetail
		}, {
			path: 'yonghuAdd',
			component: yonghuAdd
		}
		, {
			path: 'yonghuCenter',
			component: yonghuCenter
		}
		, {
			path: 'yihurenyuanList',
			component: yihurenyuanList
		}, {
			path: 'yihurenyuanDetail',
			component: yihurenyuanDetail
		}, {
			path: 'yihurenyuanAdd',
			component: yihurenyuanAdd
		}
		, {
			path: 'cunxinxiList',
			component: cunxinxiList
		}, {
			path: 'cunxinxiDetail',
			component: cunxinxiDetail
		}, {
			path: 'cunxinxiAdd',
			component: cunxinxiAdd
		}
		, {
			path: 'cunzuxinxiList',
			component: cunzuxinxiList
		}, {
			path: 'cunzuxinxiDetail',
			component: cunzuxinxiDetail
		}, {
			path: 'cunzuxinxiAdd',
			component: cunzuxinxiAdd
		}
		, {
			path: 'manbingjiluList',
			component: manbingjiluList
		}, {
			path: 'manbingjiluDetail',
			component: manbingjiluDetail
		}, {
			path: 'manbingjiluAdd',
			component: manbingjiluAdd
		}
		, {
			path: 'popupRemindList',
			component: popupRemindList
		}, {
			path: 'popupRemindDetail',
			component: popupRemindDetail
		}, {
			path: 'popupRemindAdd',
			component: popupRemindAdd
		}
        , {
            path: 'storeupList',
            component: storeupList
        }
		, {
			path: 'suifangfanganList',
			component: suifangfanganList
		}, {
			path: 'suifangfanganDetail',
			component: suifangfanganDetail
		}, {
			path: 'suifangfanganAdd',
			component: suifangfanganAdd
		}
		, {
			path: 'suifangjiluList',
			component: suifangjiluList
		}, {
			path: 'suifangjiluDetail',
			component: suifangjiluDetail
		}, {
			path: 'suifangjiluAdd',
			component: suifangjiluAdd
		}
		, {
			path: 'gaoweirenqunList',
			component: gaoweirenqunList
		}, {
			path: 'gaoweirenqunDetail',
			component: gaoweirenqunDetail
		}, {
			path: 'gaoweirenqunAdd',
			component: gaoweirenqunAdd
		}
		, {
			path: 'menzhenfuwuList',
			component: menzhenfuwuList
		}, {
			path: 'menzhenfuwuDetail',
			component: menzhenfuwuDetail
		}, {
			path: 'menzhenfuwuAdd',
			component: menzhenfuwuAdd
		}
		, {
			path: 'tijianshujuList',
			component: tijianshujuList
		}, {
			path: 'tijianshujuDetail',
			component: tijianshujuDetail
		}, {
			path: 'tijianshujuAdd',
			component: tijianshujuAdd
		}
		, {
			path: 'suifangpingjiaList',
			component: suifangpingjiaList
		}, {
			path: 'suifangpingjiaDetail',
			component: suifangpingjiaDetail
		}, {
			path: 'suifangpingjiaAdd',
			component: suifangpingjiaAdd
		}
		, {
			path: 'jiankangjiaoyuList',
			component: jiankangjiaoyuList
		}, {
			path: 'jiankangjiaoyuDetail',
			component: jiankangjiaoyuDetail
		}, {
			path: 'jiankangjiaoyuAdd',
			component: jiankangjiaoyuAdd
		}
		, {
			path: 'chatMessageList',
			component: chatMessageList
		}, {
			path: 'chatMessageDetail',
			component: chatMessageDetail
		}, {
			path: 'chatMessageAdd',
			component: chatMessageAdd
		}
		, {
			path: 'chatFriendList',
			component: chatFriendList
		}, {
			path: 'chatFriendDetail',
			component: chatFriendDetail
		}, {
			path: 'chatFriendAdd',
			component: chatFriendAdd
		}
		, {
			path: 'tongzhixinxiList',
			component: tongzhixinxiList
		}, {
			path: 'tongzhixinxiDetail',
			component: tongzhixinxiDetail
		}, {
			path: 'tongzhixinxiAdd',
			component: tongzhixinxiAdd
		}
		, {
			path: 'exampaperList',
			component: exampaperList
		}, {
			path: 'examrecordList',
			component: examrecordList
		}, {
			path: 'examfailrecord',
			component: examfailrecord
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/yonghuRegister',
		component: yonghuRegister
	}
	, {
		path: '/examination',
		component: examination
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router
