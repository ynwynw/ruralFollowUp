<template>
	<div>
		<el-dialog modal-class="edit_form_modal" class="edit_form" v-model="formVisible" :title="formTitle" width="50%" destroy-on-close :fullscreen='false'>
			<el-form class="formModel_form" ref="formRef" :model="form" :rules="rules">
				<el-row >
					<el-col :span="24">
						<el-form-item label="用户账号" prop="yonghuzhanghao">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.yonghuzhanghao?true:false"
								v-model="form.yonghuzhanghao" 
								placeholder="请选择用户账号"
								@change="yonghuzhanghaoChange">
								<el-option v-for="(item,index) in yonghuzhanghaoLists" :label="item" :value="item">
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="用户姓名" prop="yonghuxingming">
							<el-input class="list_inp" v-model="form.yonghuxingming" placeholder="用户姓名"
                                type="text"
								:readonly="!isAdd||disabledForm.yonghuxingming?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="性别" prop="xingbie">
							<el-input class="list_inp" v-model="form.xingbie" placeholder="性别"
                                type="text"
								:readonly="!isAdd||disabledForm.xingbie?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="年龄" prop="nianling">
							<el-input class="list_inp" v-model="form.nianling" placeholder="年龄"
                                type="text"
								:readonly="!isAdd||disabledForm.nianling?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="身高" prop="shengao">
							<el-input class="list_inp" v-model="form.shengao" placeholder="身高"
                                type="text"
								:readonly="!isAdd||disabledForm.shengao?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="体重" prop="tizhong">
							<el-input class="list_inp" v-model="form.tizhong" placeholder="体重"
                                type="text"
								:readonly="!isAdd||disabledForm.tizhong?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="血型" prop="xuexing">
							<el-input class="list_inp" v-model="form.xuexing" placeholder="血型"
                                type="text"
								:readonly="!isAdd||disabledForm.xuexing?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="收缩压/mmHg" prop="xueyashousuoya">
							<el-input class="list_inp" v-model.number="form.xueyashousuoya" placeholder="收缩压/mmHg"
                                type="text"
								:readonly="!isAdd||disabledForm.xueyashousuoya?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="舒张压/mmHg" prop="xueyashuzhangya">
							<el-input class="list_inp" v-model.number="form.xueyashuzhangya" placeholder="舒张压/mmHg"
                                type="text"
								:readonly="!isAdd||disabledForm.xueyashuzhangya?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="血糖" prop="xuetang">
							<el-input class="list_inp" v-model.number="form.xuetang" placeholder="血糖"
                                type="number"
                                @mousewheel.native.prevent
								:readonly="!isAdd||disabledForm.xuetang?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="血氧/％" prop="xueyang">
							<el-input class="list_inp" v-model.number="form.xueyang" placeholder="血氧/％"
                                type="text"
								:readonly="!isAdd||disabledForm.xueyang?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="是否慢病" prop="shifoumanbing">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.shifoumanbing?true:false"
								v-model="form.shifoumanbing" 
								placeholder="请选择是否慢病"
								>
								<el-option v-for="(item,index) in shifoumanbingLists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="是否高危人群" prop="shifougaoweirenqun">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.shifougaoweirenqun?true:false"
								v-model="form.shifougaoweirenqun" 
								placeholder="请选择是否高危人群"
								>
								<el-option v-for="(item,index) in shifougaoweirenqunLists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="体检报告" prop="tijianbaogao">
							<uploads
								:disabled="!isAdd||disabledForm.tijianbaogao?true:false"
								type="file"
								action="file/upload" 
								tip="请上传体检报告" 
								:limit="1" 
								style="width: 100%;text-align: left;"
								:fileUrls="form.tijianbaogao?form.tijianbaogao:''" 
								@change="tijianbaogaoUploadSuccess">
							</uploads>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="登记时间" prop="dengjishijian">
							<el-date-picker
								class="list_date"
								v-model="form.dengjishijian"
								format="YYYY-MM-DD HH:mm:ss"
								value-format="YYYY-MM-DD HH:mm:ss"
								type="datetime"
								:readonly="!isAdd||disabledForm.dengjishijian?true:false"
								placeholder="请选择登记时间" />
						</el-form-item>
					</el-col>
				</el-row>
			</el-form>
			<template #footer v-if="isAdd||type=='logistics'||type=='reply'">
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="closeClick">取消</el-button>
					<el-button class="confirm_btn" type="primary" @click="save"
						>
						提交
					</el-button>
				</span>
			</template>
		</el-dialog>
	</div>
</template>
<script setup>
	import {
		reactive,
		ref,
		getCurrentInstance,
		nextTick,
		computed,
		defineEmits
	} from 'vue'
    import {
        useStore
    } from 'vuex';
    const store = useStore()
    const user = computed(()=>store.getters['user/session'])
	const context = getCurrentInstance()?.appContext.config.globalProperties;	
	const emit = defineEmits(['formModelChange'])
	//基础信息
	const tableName = 'tijianshuju'
	const formName = '体检数据'
	//基础信息
	//form表单
	const form = ref({})
	const disabledForm = ref({
        yonghuzhanghao : false,
        yonghuxingming : false,
        xingbie : false,
        nianling : false,
        shengao : false,
        tizhong : false,
        xuexing : false,
        xueyashousuoya : false,
        xueyashuzhangya : false,
        xuetang : false,
        xueyang : false,
        shifoumanbing : false,
        shifougaoweirenqun : false,
        tijianbaogao : false,
        dengjishijian : false,
	})
	const formVisible = ref(false)
	const isAdd = ref(false)
	const formTitle = ref('')
    
	const rules = ref({
		yonghuzhanghao: [
			{required: true,message: '请输入',trigger: 'blur'}, 
		],
		yonghuxingming: [
		],
		xingbie: [
		],
		nianling: [
		],
		shengao: [
			{required: true,message: '请输入',trigger: 'blur'}, 
		],
		tizhong: [
			{required: true,message: '请输入',trigger: 'blur'}, 
		],
		xuexing: [
			{required: true,message: '请输入',trigger: 'blur'}, 
		],
		xueyashousuoya: [
			{ validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
		],
		xueyashuzhangya: [
			{ validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
		],
		xuetang: [
			{ validator: context.$toolUtil.validator.number, trigger: 'blur' },
		],
		xueyang: [
			{ validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
		],
		shifoumanbing: [
		],
		shifougaoweirenqun: [
		],
		tijianbaogao: [
		],
		dengjishijian: [
		],
	})
	//表单验证
	
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
	//用户账号列表
	const yonghuzhanghaoLists = ref([])
	//是否慢病列表
	const shifoumanbingLists = ref([])
	//是否高危人群列表
	const shifougaoweirenqunLists = ref([])
	//体检报告上传回调
	const tijianbaogaoUploadSuccess=(e)=>{
		form.value.tijianbaogao = e
	}

	//获取唯一标识
	const getUUID =()=> {
      return new Date().getTime();
    }
	//重置
	const resetForm = () => {
		form.value = {
			yonghuzhanghao: '',
			yonghuxingming: '',
			xingbie: '',
			nianling: '',
			shengao: '',
			tizhong: '',
			xuexing: '',
			xueyashousuoya: '',
			xueyashuzhangya: '',
			xuetang: '',
			xueyang: '',
			shifoumanbing: '',
			shifougaoweirenqun: '',
			tijianbaogao: '',
			dengjishijian: '',
		}
	}
	//获取info
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			let reg=new RegExp('../../../file','g')
			form.value = res.data.data
			formVisible.value = true
		})
	}
	const crossRow = ref('')
	const crossTable = ref('')
	const crossTips = ref('')
	const crossColumnName = ref('')
	const crossColumnValue = ref('')
	//初始化
	const init=(formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null)=>{
		resetForm()
			form.value.dengjishijian = context?.$toolUtil.getCurDateTime()
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'add'){
			isAdd.value = true
			formTitle.value = '新增' + formName
			formVisible.value = true
		}else if(formType == 'info'){
			isAdd.value = false
			formTitle.value = '查看' + formName
			getInfo()
		}else if(formType == 'edit'){
			isAdd.value = true
			formTitle.value = '修改' + formName
			getInfo()
		}
		else if(formType == 'cross'){
			isAdd.value = true
			formTitle.value = formNames
			// getInfo()
			for(let x in row){
				if(x=='yonghuzhanghao'){
					form.value.yonghuzhanghao = row[x];
					disabledForm.value.yonghuzhanghao = true;
					continue;
				}
				if(x=='yonghuxingming'){
					form.value.yonghuxingming = row[x];
					disabledForm.value.yonghuxingming = true;
					continue;
				}
				if(x=='xingbie'){
					form.value.xingbie = row[x];
					disabledForm.value.xingbie = true;
					continue;
				}
				if(x=='nianling'){
					form.value.nianling = row[x];
					disabledForm.value.nianling = true;
					continue;
				}
				if(x=='shengao'){
					form.value.shengao = row[x];
					disabledForm.value.shengao = true;
					continue;
				}
				if(x=='tizhong'){
					form.value.tizhong = row[x];
					disabledForm.value.tizhong = true;
					continue;
				}
				if(x=='xuexing'){
					form.value.xuexing = row[x];
					disabledForm.value.xuexing = true;
					continue;
				}
				if(x=='xueyashousuoya'){
					form.value.xueyashousuoya = row[x];
					disabledForm.value.xueyashousuoya = true;
					continue;
				}
				if(x=='xueyashuzhangya'){
					form.value.xueyashuzhangya = row[x];
					disabledForm.value.xueyashuzhangya = true;
					continue;
				}
				if(x=='xuetang'){
					form.value.xuetang = row[x];
					disabledForm.value.xuetang = true;
					continue;
				}
				if(x=='xueyang'){
					form.value.xueyang = row[x];
					disabledForm.value.xueyang = true;
					continue;
				}
				if(x=='shifoumanbing'){
					form.value.shifoumanbing = row[x];
					disabledForm.value.shifoumanbing = true;
					continue;
				}
				if(x=='shifougaoweirenqun'){
					form.value.shifougaoweirenqun = row[x];
					disabledForm.value.shifougaoweirenqun = true;
					continue;
				}
				if(x=='tijianbaogao'){
					form.value.tijianbaogao = row[x];
					disabledForm.value.tijianbaogao = true;
					continue;
				}
				if(x=='dengjishijian'){
					form.value.dengjishijian = row[x];
					disabledForm.value.dengjishijian = true;
					continue;
				}
			}
			if(row){
				crossRow.value = row
			}
			if(table){
				crossTable.value = table
			}
			if(tips){
				crossTips.value = tips
			}
			if(statusColumnName){
				crossColumnName.value = statusColumnName
			}
			if(statusColumnValue){
				crossColumnValue.value = statusColumnValue
			}
			formVisible.value = true
		}

		context?.$http({
			url: `${context?.$toolUtil.storageGet('sessionTable')}/session`,
			method: 'get'
		}).then(res => {
			var json = res.data.data
			if(json.hasOwnProperty('yonghuzhanghao')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.yonghuzhanghao = json.yonghuzhanghao
				disabledForm.value.yonghuzhanghao = true;
			}
			if(json.hasOwnProperty('yonghuxingming')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.yonghuxingming = json.yonghuxingming
				disabledForm.value.yonghuxingming = true;
			}
			if(json.hasOwnProperty('xingbie')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.xingbie = json.xingbie
				disabledForm.value.xingbie = true;
			}
		})
		context?.$http({
			url: `option/yonghu/yonghuzhanghao`,
			method: 'get'
		}).then(res=>{
			yonghuzhanghaoLists.value = res.data.data
		})
		//由上级字段带出不可改
		disabledForm.value.yonghuxingming = true;
		//由上级字段带出不可改
		disabledForm.value.xingbie = true;
		shifoumanbingLists.value = "是,否".split(',')
		shifougaoweirenqunLists.value = "是,否".split(',')
	}
	//初始化
	//声明父级调用
	defineExpose({
		init
	})
	//关闭
	const closeClick = () => {
		formVisible.value = false
	}
	const yonghuzhanghaoChange=()=>{
		context?.$http({
			url: `follow/yonghu/yonghuzhanghao?columnValue=` + form.value.yonghuzhanghao,
			method: 'get'
		}).then(res=>{
			if(res.data.data.yonghuxingming){
				form.value.yonghuxingming = res.data.data.yonghuxingming
			}
			if(res.data.data.xingbie){
				form.value.xingbie = res.data.data.xingbie
			}
		})
	}
	//富文本
	const editorChange = (e,name) =>{
		form.value[name] = e
	}
	//提交
	const save= async ()=>{
		if(form.value.tijianbaogao!=null) {
			form.value.tijianbaogao = form.value.tijianbaogao.replace(new RegExp(context?.$config.url,"g"),"");
		}
		var table = crossTable.value
		var objcross = JSON.parse(JSON.stringify(crossRow.value))
		let crossUserId = ''
		let crossRefId = ''
		let crossOptNum = ''
		if(type.value == 'cross'){
			if(crossColumnName.value!=''){
				if(!crossColumnName.value.startsWith('[')){
					for(let o in objcross){
						if(o == crossColumnName.value){
							objcross[o] = crossColumnValue.value
						}
					}
					//修改跨表数据
					changeCrossData(objcross)
				}else{
					crossUserId = user.value.id
					crossRefId = objcross['id']
					crossOptNum = crossColumnName.value.replace(/\[/,"").replace(/\]/,"")
				}
			}
		}
		formRef.value.validate((valid)=>{
			if(valid){
				if(crossUserId&&crossRefId){
					form.value.crossuserid = crossUserId
					form.value.crossrefid = crossRefId
					let params = {
						page: 1,
						limit: 1000, 
						crossuserid:form.value.crossuserid,
						crossrefid:form.value.crossrefid,
					}
					context?.$http({
						url: `${tableName}/page`,
						method: 'get', 
						params: params 
					}).then(res=>{
						if(res.data.data.total>=crossOptNum){
							context?.$toolUtil.message(`${crossTips.value}`,'error')
							return false
						}else{
							context?.$http({
								url: `${tableName}/${!form.value.id ? "save" : "update"}`,
								method: 'post', 
								data: form.value 
							}).then(async res=>{
								emit('formModelChange')
								context?.$toolUtil.message(`操作成功`,'success')
                                formVisible.value = false
							})
						}
					})
				}else{
					context?.$http({
						url: `${tableName}/${!form.value.id ? "save" : "update"}`,
						method: 'post', 
						data: form.value 
					}).then(async (res)=>{
						emit('formModelChange')
						context?.$toolUtil.message(`操作成功`,'success')
                        formVisible.value = false
					})
				}
			}else{
                context.$message.error('请完善信息')
            }
		})
	}
	//修改跨表数据
	const changeCrossData = async (row)=>{
        if(type.value == 'cross'){
            await context?.$http({
                url: `${crossTable.value}/update`,
                method: 'post',
                data: row
            }).then(res=>{})
        }
	}
</script>
<style lang="scss" scoped>
	// 表单
	.formModel_form{
		// form item
		:deep(.el-form-item) {
			//label
			.el-form-item__label {
			}
			// 内容盒子
			.el-form-item__content {
				// 输入框
				.list_inp {
				}
				//日期选择器
				.list_date {
				}
				// 下拉框
				.list_sel {
					//去掉默认样式
					.select-trigger{
						height: 100%;
						.el-input{
							height: 100%;
						}
					}
				}
				//文件上传样式
				.upload-demo {
					width: 100%;
					//外部盒子
					.el-upload-dragger {
					}
					//图标
					.el-icon--upload {
					}
					//提示文字
					.el-upload__text {
						em {
						}
					}
					//提示文字
					.el-upload__tip {
					}
				}
			}
		}
	}
	// 按钮盒子
	.formModel_btn_box {
		.cancel_btn {
		}
		.cancel_btn:hover {
		}
		
		.confirm_btn {
		}
		.confirm_btn:hover {
		}
	}
</style>
