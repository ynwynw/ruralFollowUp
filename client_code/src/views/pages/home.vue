<template>
	<div>
		<div class="home_box">
			<!-- 健康教育首页展示 -->
			<div class="homeList_view">
				<div class="homeList_title">
                    <span>健康教育展示</span>
                </div>
				<div class="home_list_two">
					<mySwiper :data="jiankangjiaoyuHomeList" :type="3"
						:loop="false"
						:navigation="true"
						:pagination="false"
						:paginationType="1"
						:scrollbar="false"
						:slidesPerView="3"
						:spaceBetween="20"
						:autoHeight="false"
						:centeredSlides="false"
						:freeMode="false"
						:effectType="0"
						:direction="horizontal"
						:autoplay="true"
						:slidesPerColumn="1">
						<template #default="scope">
							<div class="home_item animation_box" @click="detailClick('jiankangjiaoyu',scope.row.id)">
								<div class="home_img_box">
									<img class="home_img" v-if="isHttp(scope.row.fengmian)" :src="scope.row.fengmian.split(',')[0]" alt="">
									<img class="home_img" v-else :src="scope.row.fengmian?$config.url + scope.row.fengmian.split(',')[0]:''" alt="">
								</div>
								<div class="home_content">
									<div class='home_title'>
										标题：{{scope.row.biaoti}}
									</div>
								</div>
							</div>
						</template>
					</mySwiper>
				</div>
				<div class="homeList_more_view" @click="moreClick('jiankangjiaoyu')">
					<span class="homeList_more_text">查看更多 +</span>
				</div>
			</div>
			<!-- 公告资讯 -->
			<div class="newsList_view">
				<div class="ntitle"> <div class="n2">News Information</div> <div class="n1">公告资讯</div> </div>
				
				    <div class="nlist">
				         <ul> 
				        <li v-for="(item,index) in newsList" :key="index" @click="newsDetailClick(item)">
				
				          <div class="infobox">
				            <div class="nam">{{item.title}}<em></em></div>
				            <div class="info">{{item.introduction}}</div>
				          </div>
				          
				          <div class="tim"><span>{{moment(item.addtime).format('YYYY-MM-DD')}}</span></div>
				          
				          <div class="xq">查看详细 <span>→</span></div>
				          
				        </li>
				         </ul> 
				    </div>
				
				<div class="nmore" @click="moreClick('news')" style="cursor:pointer"><span>查看更多+</span></div>
			</div>

			<div class="appendBox1"></div>
		</div>
		<formModel ref="newsFormModelRef"></formModel>
	</div>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance
	} from 'vue';
	import moment from 'moment'
	import {
		useRouter
	} from 'vue-router';
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const router = useRouter()
	//健康教育首页展示
	const jiankangjiaoyuHomeList = ref([])
	const getjiankangjiaoyuHomeList = () => {
		let params = {
			page: 1,
			limit: 4,
            sort:'id',
            order:'desc',
		}
		context?.$http({
			url: 'jiankangjiaoyu/list',
			method: 'get',
			params: params
		}).then(res => {
			jiankangjiaoyuHomeList.value = res.data.data.list
			jiankangjiaoyuHomeList.value.forEach(item=>{
				if(!isHttp(item.fengmian)){
					item.imgUrls = item.fengmian.split(',').map(item=>context.$config.url+item)
				}
			})
		})
	}
	//公告资讯弹窗
	import formModel from './news/formModel'
	const newsFormModelRef = ref(null)
	//公告资讯
	const newsList = ref([])
	const getNewsList = () => {
		context?.$http({
			url: 'news/list',
			method: 'get',
			params:{
				page:1,
				limit: 4,
                sort:'id',
                order:'desc',
			}
		}).then(res=>{
			newsList.value = res.data.data.list
			newsList.value.forEach(item=>{
				if(!isHttp(item.picture)){
					item.imgUrl=context.$config.url+item.picture.split(',')[0]
				}
			})
		})
	}
	const newsDetailClick = (item) => {
		if (item && item.id){
			newsFormModelRef.value.init(item.id)
		}
	}
	//判断图片链接是否带http
	const isHttp = (str) => {
        return str && str.substr(0,4)=='http';
    }
	//跳转详情
	const detailClick = (table,id) => {
		router.push(`/index/${table}Detail?id=${id}`)
	}
	const moreClick = (table) => {
		router.push(`/index/${table}List`)
	}
	const init = () => {
		//健康教育首页展示
		getjiankangjiaoyuHomeList()
		//公告资讯
		getNewsList()
	}
	init()
</script>

<style lang="scss">
	.home_box {
	}

	// 推荐
	.recomList_view {
		.recomList_title {
		}
		// list
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
			transform: rotate(0deg) scale(1.05) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		// animation
		// 更多
		.recommend_more_view {
			.recommend_more_text {
			}
		}
	}
	// 推荐
	// 新闻资讯
	.newsList_view {

		.newsList_title {
		}
		// list
		.news_list_one {
			display: flex;
			flex-wrap: wrap;
			.news_item {
				box-shadow: 0 4px 6px rgba(0,0,0,.3);
				margin: 0 10px 10px;
				background: #fff;
				display: flex;
				width: calc(33% - 20px);
				align-items: center;
				.news_img_box {
					width: 40%;
					font-size: 0;
					.news_img {
						object-fit: cover;
						width: 100%;
						height: 200px;
					}
				}
				.news_content {
					margin: 0 0 0 20px;
					width: calc(60% - 20px);
					.news_title {
						font-weight: bold;
						font-size: 20px;
					}
					.news_text {
						font-size: 14px;
						line-height: 1.5;
					}
					.news_time {
						color: #999;
						width: 100%;
						text-align: right;
					}
				}
			}
		}
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		// animation
		// 更多
		.news_more_view {
			.news_more_text {
			}
			.el-icon {
			}
		}
	}
	// 新闻资讯
	// 首页展示
	.homeList_view {

		.homeList_title {
		}
		// list
		.home_list_two {
			display: flex;
			width: 100%;
			flex-wrap: wrap;
			.home_item {
				cursor: pointer;
				margin: 0;
				background: #fff;
				width: 100%;
				.home_img_box {
					margin: 0 0 5px;
					width: 100%;
					height: 300px;
					.home_img {
						object-fit: cover;
						width: 100%;
						height: 100%;
					}
				}
				.home_content {
					.home_title {
						overflow: hidden;
						color: #000;
						white-space: nowwrap;
						font-weight: 500;
						width: 100%;
						font-size: 16px;
						line-height: 24px;
						text-overflow: ellipsis;
						text-align: center;
					}
				}
			}
		}
		// list
		// animation
		.animation_box {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		.animation_box img {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			z-index: initial;
		}
		.animation_box img:hover {
			transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			-webkit-perspective: 1000px;
			perspective: 1000px;
			transition: 0.3s;
		}
		// animation
		// 更多
		.homeList_more_view {
			cursor: pointer;
			.homeList_more_text {
			}
		}
	}
	// 首页展示
</style>
<style lang="scss">
.home_box{
    width: 100%;
    margin: 0px auto;
    display: flex;
    flex-wrap: wrap;
    justify-content: space-between;
}
.home_box .appendBox1{
    width: 100%;
    height:0px;
    background:#f00;
    order:5;
}
/* 总盒子 */
.homeList_view{
    width: 100%;
    margin: 20px auto 0;
    padding: 15px 16%;
    background:#fff;
    border-width: 0px;
    border-style: solid;
    border-color: var(--theme2-color50);
    position:relative;
    order: 2;
    display:flex;
    flex-wrap:wrap;
    justify-content:space-between;
    align-items: flex-start;
    align-content: flex-start;
}
/* 标题 */
.homeList_view .homeList_title{
    width: 101%;
    border-width: 0 0 0px;
    border-style: solid;
    border-color: var(--theme2-color);
    margin: 0 0 20px;
    text-align:left;
}
.homeList_view .homeList_title span{
    display:inline-block;
    font-size:28px;
    color:var(--theme);
    font-weight:600;
    padding-bottom:10px;
    border-bottom:0px solid var(--theme2-color);
}

/* 样式二 总盒子 */
.homeList_view .home_list_two{

}
.homeList_view .home_list_two .item{

}
/* 箭头 */
.homeList_view .home_list_two .swiper-button-prev{
     color:var(--theme); 
}
.homeList_view .home_list_two .swiper-button-next{
     color:var(--theme); 
}

/* 更多 */
.homeList_view .homeList_more_view{
    width: auto;
    margin: 20px auto;
    z-index:999;
    text-align:center;
    cursor:pointer;
    position:absolute;
    right:16%;
    top:0px;
}
.homeList_view .homeList_more_view span{
    display: inline-block;
    background:var(--theme);
    padding:5px 10px;
    font-size: 16px;
    color:#fff;
}

/* 总盒子 */
.newsList_view {
    width: 100%;
    margin:20px 0px;
    padding: 0px 16%;
    background: url() fixed no-repeat center top / cover;
    overflow: hidden;
    position:relative;
    order: 6;
    display:block;
    text-align:center;
}

/* 自定义 start*/

/* 标题 */
.newsList_view .ntitle{
    width: 100%;
    margin: 20px 0 20px;
    z-index:999;
    text-align:left;
}
.newsList_view .ntitle .n1{
    display:inline-block;
    font-size:27px;
    color:var(--theme);
    font-weight:600;
    padding-bottom:10px;
}
.newsList_view .ntitle .n2{
    display:none;
    font-size: 18px;
    line-height:30px;
    color:#ccc;
    margin-left:5px;
}
.newsList_view .nlist{
    width: 100%;
    margin:30px auto 10px;
}
.newsList_view .nlist ul{
    margin:0;
    padding:0;
    display: flex;
    flex-wrap: wrap;
    align-items: center;
}
.newsList_view .nlist ul li{
    width: 23.5%;
    text-align: left;
    border: 0px solid #fff;
    cursor:pointer;
    margin:0 2% 30px 0;
    box-shadow: 0 0 15px rgba(0,0,0,.1);
    background:#fff;
    padding: 35px 20px;
    overflow: hidden;
    background-repeat: no-repeat;
    background-position: bottom;
    background-image: -webkit-linear-gradient(left, var(--theme), var(--theme));
    background-image: linear-gradient(to left, var(--theme), var(--theme));
    background-size: 100% 0;
    transition: all .5s;
}
.newsList_view .nlist ul li:hover{
    background-size: 100% 100%;
    color: #fff;
}
.newsList_view .nlist ul li:nth-child(4n){
    margin-right:0px;
} 
.newsList_view .nlist ul li:hover{
    border: 0px solid var(--theme);
}
.newsList_view .nlist ul li:last-child{
}
.newsList_view .nlist ul li .imgbox{
    display:none;
    width: 180px;
    height: 150px;
    margin-left:20px;
}
.newsList_view .nlist ul li .imgbox img{
    width: 100%;
    height: 100%;
    object-fit: cover;
    border-radius:0;
}

.newsList_view .nlist ul li .infobox {
    width: calc(100% - 0px);
}
.newsList_view .nlist ul li .infobox .nam {
    width: 100%;
    line-height: 40px;
    color: #333;
    font-size: 16px;
    font-weight: 600;
}
.newsList_view .nlist ul li:hover .infobox .nam{
    color: #fff;
}
.newsList_view .nlist ul li .infobox .nam em {
    display: block;
    width: 100%;
    width: 35px;
    height: 2px;
    background: var(--theme);
    margin: 10px 0;
}
.newsList_view .nlist ul li:hover .infobox .nam em {
    background: #fff;
}
.newsList_view .nlist ul li .infobox .info{
    width: 100%;
    color: #666;
    font-size: 14px;
    line-height: 24px;
    height:72px;
    overflow:hidden;
    margin-top:20px;
}
.newsList_view .nlist ul li:hover .infobox .info{
    color: #fff;
}
.newsList_view .nlist ul li .tim{
    width: 100%;
    line-height: 40px;
    color: #999;
    font-size: 15px;
    text-align:right;
}
.newsList_view .nlist ul li:hover .tim{
    color: #fff;
}
.newsList_view .nlist ul li .xq {
    width: 100%;
    color: var(--theme);
    font-size: 16px;
}
.newsList_view .nlist ul li .xq span{
    font-size: 26px;
    transition: all .4s ease;
}
.newsList_view .nlist ul li:hover .xq span{
    margin-left:10px;
}
.newsList_view .nlist ul li:hover .xq {
    color: #fff;
}

/* 更多 */
.newsList_view .nmore{
    width: auto;
    margin: 20px auto;
    z-index:999;
    text-align:center;
    cursor:pointer;
    position:absolute;
    right:16%;
    top:0px;
}
.newsList_view .nmore span{
    display: inline-block;
    background:var(--theme);
    padding:5px 10px;
    font-size: 16px;
    color:#fff;
}
/* 自定义 end*/

</style>