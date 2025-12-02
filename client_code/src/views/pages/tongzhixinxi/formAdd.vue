<template>
  <div class="edit_view" :style="{}">
    <div class="breadcrumb-wrapper" style="width: 100%">
      <div class="bread_view">
        <el-breadcrumb separator="Ξ" class="breadcrumb">
          <el-breadcrumb-item class="first_breadcrumb" :to="{ path: '/' }"
            >首页</el-breadcrumb-item
          >
          <el-breadcrumb-item
            class="second_breadcrumb"
            v-for="(item, index) in breadList"
            :key="index"
            >{{ item.name }}</el-breadcrumb-item
          >
        </el-breadcrumb>
      </div>
    </div>
    <el-form
      ref="formRef"
      :model="form"
      class="add_form"
      label-width="120px"
      :rules="rules"
    >
      <el-row>
        <el-col :span="12">
          <el-form-item label="用户账号" prop="yonghuzhanghao">
            <el-select
              class="list_sel"
              :disabled="!isAdd || disabledForm.yonghuzhanghao ? true : false"
              v-model="form.yonghuzhanghao"
              placeholder="请选择用户账号"
              style="width: 100%"
              @change="yonghuzhanghaoChange"
            >
              <el-option
                v-for="(item, index) in yonghuzhanghaoLists"
                :label="item"
                :value="item"
              >
              </el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="用户姓名" prop="yonghuxingming">
            <el-input
              class="list_inp"
              v-model="form.yonghuxingming"
              placeholder="用户姓名"
              type="text"
              :readonly="!isAdd || disabledForm.yonghuxingming ? true : false"
            />
          </el-form-item>
        </el-col>

        <el-col :span="12">
          <el-form-item label="通知标题" prop="tongzhibiaoti">
            <el-input
              class="list_inp"
              v-model="form.tongzhibiaoti"
              placeholder="通知标题"
              type="text"
              :readonly="!isAdd || disabledForm.tongzhibiaoti ? true : false"
            />
          </el-form-item>
        </el-col>

        <el-col :span="24">
          <el-form-item label="封面" prop="fengmian">
            <uploads
              :disabled="!isAdd || disabledForm.fengmian ? true : false"
              action="file/upload"
              tip="请上传封面"
              style="width: 100%; text-align: left"
              :fileUrls="form.fengmian ? form.fengmian : ''"
              @change="fengmianUploadSuccess"
            >
            </uploads>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="时间" prop="shijian">
            <el-date-picker
              class="list_date"
              v-model="form.shijian"
              format="YYYY-MM-DD HH:mm:ss"
              value-format="YYYY-MM-DD HH:mm:ss"
              type="datetime"
              style="width: 100%"
              :readonly="!isAdd || disabledForm.shijian ? true : false"
              placeholder="请选择时间"
            />
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="内容" prop="neirong">
            <editor
              class="list_editor"
              :value="form.neirong"
              placeholder="请输入内容"
              :readonly="!isAdd || disabledForm.neirong ? true : false"
              @change="(e) => editorChange(e, 'neirong')"
            ></editor>
          </el-form-item>
        </el-col>
      </el-row>
      <div class="formModel_btn_box">
        <el-button class="formModel_cancel" @click="backClick">取消</el-button>
        <el-button class="formModel_confirm" @click="save" type="success">
          保存
        </el-button>
      </div>
    </el-form>
  </div>
</template>
<script setup>
import {
  ref,
  getCurrentInstance,
  watch,
  onUnmounted,
  onMounted,
  nextTick,
  computed,
} from 'vue'
import { useRoute, useRouter } from 'vue-router'
import moment from 'moment'
const context = getCurrentInstance()?.appContext.config.globalProperties
const route = useRoute()
const router = useRouter()
//基础信息
const tableName = 'tongzhixinxi'
const formName = '通知信息'
//基础信息
const breadList = ref([
  {
    name: formName,
  },
])
//获取唯一标识
const getUUID = () => {
  return new Date().getTime()
}
//form表单
const form = ref({
  yonghuzhanghao: '',
  yonghuxingming: '',
  tongzhibiaoti: '',
  fengmian: '',
  neirong: '',
  shijian: '',
})
const formRef = ref(null)
const id = ref(0)
const type = ref('')
const disabledForm = ref({
  yonghuzhanghao: false,
  yonghuxingming: false,
  tongzhibiaoti: false,
  fengmian: false,
  neirong: false,
  shijian: false,
})
const isAdd = ref(false)
//表单验证
const rules = ref({
  yonghuzhanghao: [],
  yonghuxingming: [],
  tongzhibiaoti: [],
  fengmian: [],
  neirong: [],
  shijian: [],
})
//用户账号列表
const yonghuzhanghaoLists = ref([])
//封面上传回调
const fengmianUploadSuccess = (e) => {
  form.value.fengmian = e
}
//methods

//methods
//获取info
const getInfo = () => {
  context
    ?.$http({
      url: `${tableName}/info/${id.value}`,
      method: 'get',
    })
    .then((res) => {
      let reg = new RegExp('../../../file', 'g')
      res.data.data.neirong = res.data.data.neirong.replace(
        reg,
        '../../../ruralFollowUp/file'
      )
      form.value = res.data.data
    })
}
const crossRow = ref('')
const crossTable = ref('')
const crossTips = ref('')
const crossColumnName = ref('')
const crossColumnValue = ref('')
//初始化
const init = (
  formId = null,
  formType = 'add',
  formNames = '',
  row = null,
  table = null,
  statusColumnName = null,
  tips = null,
  statusColumnValue = null
) => {
  form.value.shijian = context?.$toolUtil.getCurDateTime()
  if (formId) {
    id.value = formId
    type.value = formType
  }
  if (formType == 'add') {
    isAdd.value = true
  } else if (formType == 'info') {
    isAdd.value = false
    getInfo()
  } else if (formType == 'edit') {
    isAdd.value = true
    getInfo()
  } else if (formType == 'cross') {
    isAdd.value = true
    // getInfo()
    for (let x in row) {
      if (x == 'yonghuzhanghao') {
        form.value.yonghuzhanghao = row[x]
        disabledForm.value.yonghuzhanghao = true
        continue
      }
      if (x == 'yonghuxingming') {
        form.value.yonghuxingming = row[x]
        disabledForm.value.yonghuxingming = true
        continue
      }
      if (x == 'tongzhibiaoti') {
        form.value.tongzhibiaoti = row[x]
        disabledForm.value.tongzhibiaoti = true
        continue
      }
      if (x == 'fengmian') {
        form.value.fengmian = row[x]
        disabledForm.value.fengmian = true
        continue
      }
      if (x == 'neirong') {
        form.value.neirong = row[x]
        disabledForm.value.neirong = true
        continue
      }
      if (x == 'shijian') {
        form.value.shijian = row[x]
        disabledForm.value.shijian = true
        continue
      }
    }
    if (row) {
      crossRow.value = row
    }
    if (table) {
      crossTable.value = table
    }
    if (tips) {
      crossTips.value = tips
    }
    if (statusColumnName) {
      crossColumnName.value = statusColumnName
    }
    if (statusColumnValue) {
      crossColumnValue.value = statusColumnValue
    }
  }
  context
    ?.$http({
      url: `${context?.$toolUtil.storageGet('frontSessionTable')}/session`,
      method: 'get',
    })
    .then((res) => {
      var json = res.data.data
      if (localStorage.getItem('autoSave')) {
        localStorage.removeItem('autoSave')
        save()
      }
    })
  context
    ?.$http({
      url: `option/yonghu/yonghuzhanghao`,
      method: 'get',
    })
    .then((res) => {
      yonghuzhanghaoLists.value = res.data.data
    })
  //由上级字段带出不可改
  disabledForm.value.yonghuxingming = true
}
//初始化
//取消
const backClick = () => {
  history.back()
}
//用户账号回调
const yonghuzhanghaoChange = () => {
  context
    ?.$http({
      url:
        `follow/yonghu/yonghuzhanghao?columnValue=` + form.value.yonghuzhanghao,
      method: 'get',
    })
    .then((res) => {
      //带出用户姓名字段
      if (res.data.data.yonghuxingming) {
        form.value.yonghuxingming = res.data.data.yonghuxingming
      }
    })
}
//富文本数据回调
const editorChange = (e, name) => {
  form.value[name] = e
}
//提交
const save = () => {
  if (form.value.fengmian != null) {
    form.value.fengmian = form.value.fengmian.replace(
      new RegExp(context?.$config.url, 'g'),
      ''
    )
  }
  var table = crossTable.value
  var objcross = JSON.parse(JSON.stringify(crossRow.value))
  let crossUserId = ''
  let crossRefId = ''
  let crossOptNum = ''
  if (type.value == 'cross') {
    if (crossColumnName.value != '') {
      if (!crossColumnName.value.startsWith('[')) {
        for (let o in objcross) {
          if (o == crossColumnName.value) {
            objcross[o] = crossColumnValue.value
          }
        }
        //修改跨表数据
        changeCrossData(objcross)
      } else {
        crossUserId = context?.$toolUtil.storageGet('userid')
        crossRefId = objcross['id']
        crossOptNum = crossColumnName.value.replace(/\[/, '').replace(/\]/, '')
      }
    }
  }
  formRef.value.validate((valid) => {
    if (valid) {
      if (crossUserId && crossRefId) {
        form.value.crossuserid = crossUserId
        form.value.crossrefid = crossRefId
        let params = {
          page: 1,
          limit: 1000,
          crossuserid: form.value.crossuserid,
          crossrefid: form.value.crossrefid,
        }
        context
          ?.$http({
            url: `${tableName}/page`,
            method: 'get',
            params: params,
          })
          .then((res) => {
            if (res.data.data.total >= crossOptNum) {
              context?.$toolUtil.message(`${crossTips.value}`, 'error')
              return false
            } else {
              context
                ?.$http({
                  url: `${tableName}/${!form.value.id ? 'save' : 'update'}`,
                  method: 'post',
                  data: form.value,
                })
                .then((res) => {
                  context?.$toolUtil.message(`操作成功`, 'success')
                  history.back()
                })
            }
          })
      } else {
        context
          ?.$http({
            url: `${tableName}/${!form.value.id ? 'save' : 'update'}`,
            method: 'post',
            data: form.value,
          })
          .then((res) => {
            context?.$toolUtil.message(`操作成功`, 'success')
            history.back()
          })
      }
    }
  })
}
//修改跨表数据
const changeCrossData = (row) => {
  if (type.value == 'cross') {
    context
      ?.$http({
        url: `${crossTable.value}/update`,
        method: 'post',
        data: row,
      })
      .then((res) => {})
  }
}
onMounted(() => {
  type.value = route.query.type ? route.query.type : 'add'
  let row = null
  let table = null
  let statusColumnName = null
  let tips = null
  let statusColumnValue = null
  if (type.value == 'cross') {
    row = context?.$toolUtil.storageGet('crossObj')
      ? JSON.parse(context?.$toolUtil.storageGet('crossObj'))
      : {}
    table = context?.$toolUtil.storageGet('crossTable')
    statusColumnName = context?.$toolUtil.storageGet('crossStatusColumnName')
    tips = context?.$toolUtil.storageGet('crossTips')
    statusColumnValue = context?.$toolUtil.storageGet('crossStatusColumnValue')
  }
  init(
    route.query.id ? route.query.id : null,
    type.value,
    '',
    row,
    table,
    statusColumnName,
    tips,
    statusColumnValue
  )
})
onUnmounted(() => {
  Object.keys(localStorage).map((item) => {
    if (item.startsWith('cross')) {
      localStorage.removeItem(item)
    }
  })
})
</script>
<style lang="scss" scoped>
// 面包屑盒子
.bread_view {
  :deep(.breadcrumb) {
    .el-breadcrumb__separator {
    }
    .first_breadcrumb {
      .el-breadcrumb__inner {
      }
    }
    .second_breadcrumb {
      .el-breadcrumb__inner {
      }
    }
  }
}
// 表单
.add_form {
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
        .select-trigger {
          height: 100%;
          .el-input {
            height: 100%;
          }
        }
      }
      // 富文本
      .list_editor {
      }
      //图片上传样式
      .el-upload-list {
        //提示语
        .el-upload__tip {
        }
        //外部盒子
        .el-upload--picture-card {
          //图标
          .el-icon {
          }
        }
        .el-upload-list__item {
        }
      }
    }
  }
}
// 按钮盒子
.formModel_btn_box {
  .formModel_cancel {
  }
  .formModel_cancel:hover {
  }

  .formModel_confirm {
  }
  .formModel_confirm:hover {
  }
}
</style>
<style lang="scss">
.edit_view {
  width: 1200px;
  margin: 20px auto;
  padding: 20px 20px 20px;
  background: #fff;
  overflow: hidden;
  border: 0px solid #eee;
  font-size: 16px;
  color: #666;
}
.edit_view .add_form {
  width: 100%;
  padding: 30px;
  border: 0px solid #eee;
}
.edit_view .add_form .el-form-item {
  margin: 0px 0px 20px;
  display: flex;
}
.edit_view .add_form .el-form-item .el-form-item__label {
  width: 150px;
  background: none;
  text-align: right;
  display: block;
  font-size: 16px;
  color: rgb(51, 51, 51);
  font-weight: 500;
}
.edit_view .add_form .el-form-item .el-form-item__content {
  display: flex;
  justify-content: flex-start;
  align-items: center;
  flex-wrap: wrap;
  width: calc(100% - 120px);
}
.edit_view .add_form .el-form-item .el-form-item__content .list_inp {
  height: 36px;
  line-height: 36px;
  border: 1px solid rgb(221, 221, 221);
  padding: 0px 10px;
  width: 100%;
  box-sizing: border-box;
  background: rgb(255, 255, 255);
  font-size: 16px;
}

.edit_view .add_form .el-form-item .el-form-item__content .list_sel {
  line-height: 36px;
  border: 1px solid rgb(221, 221, 221);
  box-sizing: border-box;
  width: calc(100% - 0px);
  padding: 0px 10px;
  border-radius: 0px;
  background: rgb(255, 255, 255);
  font-size: 16px;
}

.edit_view .add_form .el-form-item .el-form-item__content .list_date {
  line-height: 36px;
  border: 1px solid rgb(221, 221, 221);
  box-sizing: border-box;
  width: 100%;
  border-radius: 0px;
  background: rgb(255, 255, 255);
  font-size: 16px;
}

.edit_view
  .add_form
  .el-form-item
  .el-form-item__content
  .el-upload--picture-card {
  background-color: rgb(255, 255, 255);
  width: 100px;
  height: 90px;
  line-height: 100px;
  text-align: center;
  border: 1px solid rgb(221, 221, 221);
  border-radius: 0px;
  cursor: pointer;
}

.edit_view
  .add_form
  .el-form-item
  .el-form-item__content
  .el-upload--picture-card
  .el-icon {
  font-size: 32px;
  color: #999;
}
.edit_view
  .add_form
  .el-form-item
  .el-form-item__content
  .el-upload--picture-card
  .el-icon
  svg {
  color: #999;
}

.edit_view
  .add_form
  .el-form-item
  .el-form-item__content
  .img-uploader
  .el-upload__tip {
  font-size: 15px;
  color: #666;
  margin: 0;
}

.edit_view .add_form .el-form-item .el-form-item__content .list_editor {
  width: 100%;
  height: auto;
  margin: 0px;
  padding: 0px;
  border-radius: 0px;
  background: rgb(255, 255, 255);
  border: 1px solid rgb(221, 221, 221);
  min-height: 300px;
}
</style>
