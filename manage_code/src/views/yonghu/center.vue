<template>
	<div>
		<div class="center_view edit_form">
			<el-form class="userinfo_form" ref="userinfoFormRef" :model="form">
				<el-row>
					<el-col :span="24">
						<el-form-item label="用户账号" prop="yonghuzhanghao">
							<el-input class="list_inp" v-model="user.yonghuzhanghao" readonly placeholder="用户账号" clearable />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="用户姓名" prop="yonghuxingming">
							<el-input class="list_inp" v-model="user.yonghuxingming"  placeholder="用户姓名" clearable />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="头像" prop="touxiang">
							<uploads
								action="file/upload" 
								tip="请上传头像"
								style="width: 100%;text-align: left;"
								:fileUrls="user.touxiang?user.touxiang:''" 
								@change="yonghutouxiangUploadSuccess">
							</uploads>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="性别" prop="xingbie">
							<el-select 
								class="list_sel" 
								v-model="user.xingbie" 
								placeholder="请选择性别"
								>
								<el-option v-for="item in yonghuxingbieLists" :label="item" :value="item"></el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="电话号码" prop="dianhuahaoma">
							<el-input class="list_inp" v-model="user.dianhuahaoma"  placeholder="电话号码" clearable />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="出生日期" prop="chushengriqi">
							<el-date-picker
								class="list_date"
								v-model="user.chushengriqi"
								format="YYYY 年 MM 月 DD 日"
								value-format="YYYY-MM-DD"
								type="datetime"
								placeholder="出生日期" />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="村名" prop="cunming">
							<el-select 
								class="list_sel" 
								v-model="user.cunming" 
								placeholder="请选择村名"
								>
								<el-option v-for="item in yonghucunmingLists" :label="item" :value="item"></el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="村组名称" prop="cunzumingcheng">
							<el-select 
								class="list_sel" 
								v-model="user.cunzumingcheng" 
								placeholder="请选择村组名称"
								>
								<el-option v-for="item in yonghucunzumingchengLists" :label="item" :value="item"></el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="家庭住址" prop="jiatingzhuzhi">
							<el-input class="list_inp" v-model="user.jiatingzhuzhi"  placeholder="家庭住址" clearable />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="高危人群" prop="gaoweirenqun">
							<el-select 
								class="list_sel" 
								v-model="user.gaoweirenqun" 
								placeholder="请选择高危人群"
								>
								<el-option v-for="item in yonghugaoweirenqunLists" :label="item" :value="item"></el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<span class="formModel_btn_box">
						<el-button class='confirm_btn' type="primary" @click="onSubmit">保存</el-button>
					</span>
				</el-row>
			</el-form>
		</div>
	</div>
</template>

<script setup>
	import { isNumber,isIntNumer,isEmail,isMobile,isPhone,isURL,checkIdCard } from "@/utils/toolUtil";
	import {
		reactive,
		ref,
		getCurrentInstance
	} from 'vue'
	import { useStore } from 'vuex'
	const store = useStore()
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const tableName = ref('yonghu')
	const user = ref({})
	const yonghuxingbieLists = ref([])
	const yonghucunmingLists = ref([])
	const yonghucunzumingchengLists = ref([])
	const yonghugaoweirenqunLists = ref([])
	const init = () => {
		yonghuxingbieLists.value = "男,女".split(',')
		context?.$http({
			url:`option/cunxinxi/cunming`,
			method:'get'
		}).then(res=>{
			yonghucunmingLists.value = res.data.data
		})
		context?.$http({
			url:`option/cunzuxinxi/cunming`,
			method:'get'
		}).then(res=>{
			yonghucunzumingchengLists.value = res.data.data
		})
		yonghugaoweirenqunLists.value = "是,否".split(',')
	}
	const yonghutouxiangUploadSuccess=(fileUrls)=> {
	    user.value.touxiang = fileUrls;
	}
	const onSubmit = () => {
		if((!user.value.yonghuzhanghao)){
			context?.$toolUtil.message(`用户账号不能为空`,'error')
			return false
		}
		if((!user.value.yonghumima)){
			context?.$toolUtil.message(`用户密码不能为空`,'error')
			return false
		}
		if((!user.value.yonghuxingming)){
			context?.$toolUtil.message(`用户姓名不能为空`,'error')
			return false
		}
		if(user.value.touxiang!=null){
			user.value.touxiang = user.value.touxiang.replace(new RegExp(context?.$config.url,"g"),"");
		}
		if((user.value.dianhuahaoma)&&(!context?.$toolUtil.isMobile(user.value.dianhuahaoma))){
			context?.$toolUtil.message(`电话号码应输入手机格式`,'error')
			return false
		}
		store.dispatch('user/update',user.value).then(res=>{
			if(res?.data&&res.data.code==0)context?.$toolUtil.message('修改成功','success')
		})

	}
	const getInfo = () => {
		context?.$http({
			url: `${tableName.value}/session`,
			method: 'get'
		}).then(res => {
			user.value = res.data.data
			init()
		})
	}
	getInfo()
</script>

<style lang="scss" scoped>
	// 表单
	.userinfo_form {
		// form item
		:deep(.el-form-item) {
			// 内容盒子
			.el-form-item__content{
			}
			// 输入框
			.list_inp {
			}
			//日期选择器
			.list_date {
			}
			//下拉框样式
			.list_sel {
				//去掉默认样式
				.select-trigger{
					height: 100%;
					.el-input{
						height: 100%;
					}
				}
			}
			//图片上传样式
			.el-upload-list  {
				//提示语
				.el-upload__tip {
				}
				//外部盒子
				.el-upload--picture-card {
					//图标
					.el-icon{
					}
				}
				.el-upload-list__item {
				}
			}

		}
		// 按钮盒子
		.formModel_btn_box {
			// 确定按钮
			.confirm_btn {
			}
			// 确定按钮-悬浮
			.confirm_btn:hover {
			}
		}
	}
</style>
