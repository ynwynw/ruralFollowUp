<template>
  <div class="home_view">
    <div class="projectTitle">欢迎使用 {{ projectName }}</div>
    <div class="count_list">
      <el-collapse-transition v-if="btnAuth('yonghu', '首页总数')">
        <el-card
          v-show="countTypeList.closeyonghuCountType"
          class="card_view count-item"
        >
          <template #header>
            <div class="index_card_head">
              <div class="card_head_title">用户</div>
              <div class="card_head_right">
                <el-icon
                  @click="countTypeClick('hiddenyonghuCountType')"
                  class="showIcons"
                  :class="
                    countTypeList.hiddenyonghuCountType ? 'showIcons1' : ''
                  "
                >
                  <ArrowUpBold />
                </el-icon>
                <el-icon
                  @click="countTypeClick('closeyonghuCountType')"
                  class="closeIcons"
                >
                  <CloseBold />
                </el-icon>
              </div>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="count_item"
              v-show="countTypeList.hiddenyonghuCountType"
            >
              <div class="count_title">用户总数</div>
              <div class="count_num">{{ yonghuCount }}</div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
      <el-collapse-transition v-if="btnAuth('yihurenyuan', '首页总数')">
        <el-card
          v-show="countTypeList.closeyihurenyuanCountType"
          class="card_view count-item"
        >
          <template #header>
            <div class="index_card_head">
              <div class="card_head_title">医护人员</div>
              <div class="card_head_right">
                <el-icon
                  @click="countTypeClick('hiddenyihurenyuanCountType')"
                  class="showIcons"
                  :class="
                    countTypeList.hiddenyihurenyuanCountType ? 'showIcons1' : ''
                  "
                >
                  <ArrowUpBold />
                </el-icon>
                <el-icon
                  @click="countTypeClick('closeyihurenyuanCountType')"
                  class="closeIcons"
                >
                  <CloseBold />
                </el-icon>
              </div>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="count_item"
              v-show="countTypeList.hiddenyihurenyuanCountType"
            >
              <div class="count_title">医护人员总数</div>
              <div class="count_num">{{ yihurenyuanCount }}</div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
      <el-collapse-transition v-if="btnAuth('manbingjilu', '首页总数')">
        <el-card
          v-show="countTypeList.closemanbingjiluCountType"
          class="card_view count-item"
        >
          <template #header>
            <div class="index_card_head">
              <div class="card_head_title">慢病记录</div>
              <div class="card_head_right">
                <el-icon
                  @click="countTypeClick('hiddenmanbingjiluCountType')"
                  class="showIcons"
                  :class="
                    countTypeList.hiddenmanbingjiluCountType ? 'showIcons1' : ''
                  "
                >
                  <ArrowUpBold />
                </el-icon>
                <el-icon
                  @click="countTypeClick('closemanbingjiluCountType')"
                  class="closeIcons"
                >
                  <CloseBold />
                </el-icon>
              </div>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="count_item"
              v-show="countTypeList.hiddenmanbingjiluCountType"
            >
              <div class="count_title">慢病记录总数</div>
              <div class="count_num">{{ manbingjiluCount }}</div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
      <el-collapse-transition v-if="btnAuth('gaoweirenqun', '首页总数')">
        <el-card
          v-show="countTypeList.closegaoweirenqunCountType"
          class="card_view count-item"
        >
          <template #header>
            <div class="index_card_head">
              <div class="card_head_title">高危人群</div>
              <div class="card_head_right">
                <el-icon
                  @click="countTypeClick('hiddengaoweirenqunCountType')"
                  class="showIcons"
                  :class="
                    countTypeList.hiddengaoweirenqunCountType
                      ? 'showIcons1'
                      : ''
                  "
                >
                  <ArrowUpBold />
                </el-icon>
                <el-icon
                  @click="countTypeClick('closegaoweirenqunCountType')"
                  class="closeIcons"
                >
                  <CloseBold />
                </el-icon>
              </div>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="count_item"
              v-show="countTypeList.hiddengaoweirenqunCountType"
            >
              <div class="count_title">高危人群总数</div>
              <div class="count_num">{{ gaoweirenqunCount }}</div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
    </div>
    <div class="card_list">
      <el-collapse-transition v-if="btnAuth('manbingjilu', '首页统计')">
        <el-card
          v-show="cardTypeList.closemanbingjiluChartType1"
          class="card_view chart-item"
        >
          <template #header>
            <div class="index_card_head">
              <div class="card_head_title">慢病记录</div>
              <div class="card_head_right">
                <el-icon
                  @click="cardTypeClick('hiddenmanbingjiluChartType1')"
                  class="showIcons"
                  :class="
                    cardTypeList.hiddenmanbingjiluChartType1 ? 'showIcons1' : ''
                  "
                >
                  <ArrowUpBold />
                </el-icon>
                <el-icon
                  @click="cardTypeClick('closemanbingjiluChartType1')"
                  class="closeIcons"
                >
                  <CloseBold />
                </el-icon>
              </div>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="card_item"
              v-show="cardTypeList.hiddenmanbingjiluChartType1"
            >
              <div
                id="manbingjiluxingbieEchart1"
                class="Echart"
                style="width: 100%; height: 400px"
              ></div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
      <el-collapse-transition v-if="btnAuth('manbingjilu', '首页统计')">
        <el-card
          v-show="cardTypeList.closemanbingjiluChartType2"
          class="card_view chart-item"
        >
          <template #header>
            <div class="index_card_head">
              <div class="card_head_title">慢病记录</div>
              <div class="card_head_right">
                <el-icon
                  @click="cardTypeClick('hiddenmanbingjiluChartType2')"
                  class="showIcons"
                  :class="
                    cardTypeList.hiddenmanbingjiluChartType2 ? 'showIcons2' : ''
                  "
                >
                  <ArrowUpBold />
                </el-icon>
                <el-icon
                  @click="cardTypeClick('closemanbingjiluChartType2')"
                  class="closeIcons"
                >
                  <CloseBold />
                </el-icon>
              </div>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="card_item"
              v-show="cardTypeList.hiddenmanbingjiluChartType2"
            >
              <div
                id="manbingjilubingzhongEchart2"
                class="Echart"
                style="width: 100%; height: 400px"
              ></div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
      <el-collapse-transition v-if="btnAuth('suifangjilu', '首页统计')">
        <el-card
          v-show="cardTypeList.closesuifangjiluChartType1"
          class="card_view chart-item"
        >
          <template #header>
            <div class="index_card_head">
              <div class="card_head_title">随访记录</div>
              <div class="card_head_right">
                <el-icon
                  @click="cardTypeClick('hiddensuifangjiluChartType1')"
                  class="showIcons"
                  :class="
                    cardTypeList.hiddensuifangjiluChartType1 ? 'showIcons1' : ''
                  "
                >
                  <ArrowUpBold />
                </el-icon>
                <el-icon
                  @click="cardTypeClick('closesuifangjiluChartType1')"
                  class="closeIcons"
                >
                  <CloseBold />
                </el-icon>
              </div>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="card_item"
              v-show="cardTypeList.hiddensuifangjiluChartType1"
            >
              <div
                id="suifangjilucishuEchart1"
                class="Echart"
                style="width: 100%; height: 400px"
              ></div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
      <el-collapse-transition v-if="btnAuth('suifangpingjia', '首页统计')">
        <el-card
          v-show="cardTypeList.closesuifangpingjiaChartType1"
          class="card_view chart-item"
        >
          <template #header>
            <div class="index_card_head">
              <div class="card_head_title">随访评价</div>
              <div class="card_head_right">
                <el-icon
                  @click="cardTypeClick('hiddensuifangpingjiaChartType1')"
                  class="showIcons"
                  :class="
                    cardTypeList.hiddensuifangpingjiaChartType1
                      ? 'showIcons1'
                      : ''
                  "
                >
                  <ArrowUpBold />
                </el-icon>
                <el-icon
                  @click="cardTypeClick('closesuifangpingjiaChartType1')"
                  class="closeIcons"
                >
                  <CloseBold />
                </el-icon>
              </div>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="card_item"
              v-show="cardTypeList.hiddensuifangpingjiaChartType1"
            >
              <div
                id="suifangpingjiafuwupingjiaEchart1"
                class="Echart"
                style="width: 100%; height: 400px"
              ></div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
    </div>
  </div>
</template>

<script setup>
import { inject, nextTick, ref, getCurrentInstance } from 'vue'
const context = getCurrentInstance()?.appContext.config.globalProperties
const projectName = context.$project.projectName
const countTypeList = ref({})
const getCountList = () => {
  countTypeList.value.closeyonghuCountType = true
  countTypeList.value.hiddenyonghuCountType = true
  if (btnAuth('yonghu', '首页总数')) {
    getyonghuCount()
  }
  countTypeList.value.closeyihurenyuanCountType = true
  countTypeList.value.hiddenyihurenyuanCountType = true
  if (btnAuth('yihurenyuan', '首页总数')) {
    getyihurenyuanCount()
  }
  countTypeList.value.closemanbingjiluCountType = true
  countTypeList.value.hiddenmanbingjiluCountType = true
  if (btnAuth('manbingjilu', '首页总数')) {
    getmanbingjiluCount()
  }
  countTypeList.value.closegaoweirenqunCountType = true
  countTypeList.value.hiddengaoweirenqunCountType = true
  if (btnAuth('gaoweirenqun', '首页总数')) {
    getgaoweirenqunCount()
  }
}
const yonghuCount = ref(0)
const getyonghuCount = () => {
  context
    ?.$http({
      url: 'yonghu/count',
      method: 'get',
    })
    .then((res) => {
      yonghuCount.value = res.data.data
    })
}
const yihurenyuanCount = ref(0)
const getyihurenyuanCount = () => {
  context
    ?.$http({
      url: 'yihurenyuan/count',
      method: 'get',
    })
    .then((res) => {
      yihurenyuanCount.value = res.data.data
    })
}
const manbingjiluCount = ref(0)
const getmanbingjiluCount = () => {
  context
    ?.$http({
      url: 'manbingjilu/count',
      method: 'get',
    })
    .then((res) => {
      manbingjiluCount.value = res.data.data
    })
}
const gaoweirenqunCount = ref(0)
const getgaoweirenqunCount = () => {
  context
    ?.$http({
      url: 'gaoweirenqun/count',
      method: 'get',
    })
    .then((res) => {
      gaoweirenqunCount.value = res.data.data
    })
}
const countTypeClick = (e) => {
  countTypeList.value[e] = !countTypeList.value[e]
}
//权限验证
const btnAuth = (e, a) => {
  return context?.$toolUtil.isAuth(e, a)
}
let echarts = inject('echarts')
const cardTypeClick = (e) => {
  cardTypeList.value[e] = !cardTypeList.value[e]
  setTimeout(() => {
    getCardList()
  }, 1000)
}
const cardTypeList = ref({
  closemanbingjiluChartType1: true,
  hiddenmanbingjiluChartType1: true,
  closemanbingjiluChartType2: true,
  hiddenmanbingjiluChartType2: true,
  closesuifangjiluChartType1: true,
  hiddensuifangjiluChartType1: true,
  closesuifangpingjiaChartType1: true,
  hiddensuifangpingjiaChartType1: true,
})
const getCardList = () => {
  if (btnAuth('manbingjilu', '首页统计')) {
    getmanbingjiluChart1()
  }
  if (btnAuth('manbingjilu', '首页统计')) {
    getmanbingjiluChart2()
  }
  if (btnAuth('suifangjilu', '首页统计')) {
    getsuifangjiluChart1()
  }
  if (btnAuth('suifangpingjia', '首页统计')) {
    getsuifangpingjiaChart1()
  }
}
import '@/assets/js/echarts-theme'
const getmanbingjiluChart1 = () => {
  nextTick(() => {
    var xingbieEchart1 = echarts.init(
      document.getElementById('manbingjiluxingbieEchart1'),
      'theme'
    )
    context
      ?.$http({
        url: 'manbingjilu/group/xingbie',
        method: 'get',
      })
      .then((obj) => {
        let res = obj.data.data
        let xAxis = []
        let yAxis = []
        let dataList = []
        for (let i = 0; i < res.length; i++) {
          xAxis.push(res[i].xingbie)
          yAxis.push(parseFloat(res[i].total))
          dataList.push({
            value: parseFloat(res[i].total),
            name: res[i].xingbie,
          })
        }
        var option = {}
        option = {
          title: {
            text: '慢性病患者性别占比',
            left: 'center',
          },
          legend: {
            orient: 'vertical',
            left: 'left',
          },
          tooltip: {
            trigger: 'item',
            formatter: '{b} : {c} ({d}%)',
          },
          series: [
            {
              type: 'pie',
              radius: '55%',
              center: ['50%', '60%'],
              data: dataList,
              emphasis: {
                itemStyle: {
                  shadowBlur: 10,
                  shadowOffsetX: 0,
                  shadowColor: 'rgba(0, 0, 0, 0.5)',
                },
              },
            },
          ],
        }
        xingbieEchart1.clear()
        // 使用刚指定的配置项和数据显示图表。
        xingbieEchart1.setOption(option)
        //根据窗口的大小变动图表
        xingbieEchart1.resize()
      })
  })
}
const getmanbingjiluChart2 = () => {
  nextTick(() => {
    var bingzhongEchart2 = echarts.init(
      document.getElementById('manbingjilubingzhongEchart2'),
      'theme'
    )
    context
      ?.$http({
        url: 'manbingjilu/group/bingzhong',
        method: 'get',
      })
      .then((obj) => {
        let res = obj.data.data
        let xAxis = []
        let yAxis = []
        let dataList = []
        for (let i = 0; i < res.length; i++) {
          xAxis.push(res[i].bingzhong)
          yAxis.push(parseFloat(res[i].total))
          dataList.push({
            value: parseFloat(res[i].total),
            name: res[i].bingzhong,
          })
        }
        var option = {}
        option = {
          title: {
            text: '慢性病病种统计',
            left: 'center',
          },
          tooltip: {
            trigger: 'item',
            formatter: '{b} : {c}',
          },
          legend: {
            orient: 'vertical', //vertical/horizontal
            left: 'left',
          },
          series: [
            {
              type: 'funnel',
              data: dataList,
              sort: 'ascending', //ascending/descending
              gap: 2,
              label: {
                position: 'inside',
              },
              emphasis: {
                label: {
                  fontSize: 20,
                },
              },
            },
          ],
        }
        bingzhongEchart2.clear()
        // 使用刚指定的配置项和数据显示图表。
        bingzhongEchart2.setOption(option)
        //根据窗口的大小变动图表
        bingzhongEchart2.resize()
      })
  })
}
const getsuifangjiluChart1 = () => {
  nextTick(() => {
    var cishuEchart1 = echarts.init(
      document.getElementById('suifangjilucishuEchart1'),
      'theme'
    )
    context
      ?.$http({
        url: `suifangjilu/value/suifangshijian/cishu/月`,
        method: 'get',
      })
      .then((obj) => {
        let res = obj.data.data
        let xAxis = []
        let yAxis = []
        let dataList = []
        for (let i = 0; i < res.length; i++) {
          xAxis.push(res[i].suifangshijian)
          yAxis.push(parseFloat(res[i].total))
          dataList.push({
            value: parseFloat(res[i].total),
            name: res[i].suifangshijian,
          })
        }
        var option = {}
        option = {
          title: {
            text: '每月随访次数统计',
            left: 'center',
          },
          tooltip: {
            trigger: 'item',
            formatter: '{b} : {c}',
          },
          xAxis: {
            data: xAxis,
            type: 'category',
          },
          yAxis: {
            type: 'value',
          },
          series: {
            data: yAxis,
            type: 'line',
          },
        }
        cishuEchart1.clear()
        // 使用刚指定的配置项和数据显示图表。
        cishuEchart1.setOption(option)
        //根据窗口的大小变动图表
        cishuEchart1.resize()
      })
  })
}
const getsuifangpingjiaChart1 = () => {
  nextTick(() => {
    var fuwupingjiaEchart1 = echarts.init(
      document.getElementById('suifangpingjiafuwupingjiaEchart1'),
      'theme'
    )
    context
      ?.$http({
        url: 'suifangpingjia/group/fuwupingjia',
        method: 'get',
      })
      .then((obj) => {
        let res = obj.data.data
        let xAxis = []
        let yAxis = []
        let dataList = []
        for (let i = 0; i < res.length; i++) {
          xAxis.push(res[i].fuwupingjia)
          yAxis.push(parseFloat(res[i].total))
          dataList.push({
            value: parseFloat(res[i].total),
            name: res[i].fuwupingjia,
          })
        }
        var option = {}
        option = {
          title: {
            text: '服务评价统计',
            left: 'center',
          },
          legend: {
            orient: 'vertical',
            left: 'left',
          },
          tooltip: {
            trigger: 'item',
            formatter: '{b} : {c} ({d}%)',
          },
          series: [
            {
              type: 'pie',
              radius: '55%',
              center: ['50%', '60%'],
              data: dataList,
              emphasis: {
                itemStyle: {
                  shadowBlur: 10,
                  shadowOffsetX: 0,
                  shadowColor: 'rgba(0, 0, 0, 0.5)',
                },
              },
            },
          ],
        }
        fuwupingjiaEchart1.clear()
        // 使用刚指定的配置项和数据显示图表。
        fuwupingjiaEchart1.setOption(option)
        //根据窗口的大小变动图表
        fuwupingjiaEchart1.resize()
      })
  })
}

const init = () => {
  getCountList()
  getCardList()
}
init()
</script>
<style lang="scss" scoped>
// 首页盒子
.home_view {
  background-image: url('http://localhost:8080/ruralFollowUp/file/2ba09c686491481982bda72452d5ca8f.webp') !important;
}
.home_view .projectTitle {
}

.showIcons {
  transition: transform 0.3s;
  margin-right: 10px;
}

.showIcons1 {
  transform: rotate(-180deg);
}

// 总数盒子
.count_list {
  // 总数card
  .card_view {
    // card头部
    .el-card__header {
      // 头部盒子
      .index_card_head {
        // 标题
        .card_head_title {
        }
        // 按钮盒子
        .card_head_right {
          // 按钮
          .el-icon {
          }
        }
      }
    }
    // body
    .el-card__body {
      // body盒子
      .count_item {
        // 总数标题
        .count_title {
        }
        // 总数数字
        .count_num {
        }
      }
    }
  }
}

// 统计图盒子
.card_list {
  // 统计图card
  .card_view {
    // 头部
    .el-card__header {
      // 头部盒子
      .index_card_head {
        // 标题
        .card_head_title {
        }
        // 按钮盒子
        .card_head_right {
          // 按钮
          .el-icon {
          }
        }
      }
    }
    // body
    .el-card__body {
      // body盒子
      .card_item {
      }
    }
  }
}
</style>
<style>
/*总盒子*/
.home_view {
  padding: 20px 30px 20px 40px;
  margin: 0px;
  height: auto;
  min-height: 100vh;
  background: url() no-repeat center top / cover !important;
  width: 100%;
  border-radius: 0px;
  display: flex;
  flex-wrap: wrap;
  align-items: flex-start;
}
.home_view .projectTitle {
  width: 100%;
  font-size: 26px;
  font-weight: bold;
  padding: 40px 0px 20px;
  height: auto;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0px 0px 20px;
  color: rgb(55, 55, 55);
}

/*总数*/
/*总盒子*/
.home_view .count_list {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  padding: 0px 0px 20px;
  width: 100%;
  align-items: flex-start;
}
/*卡片盒子*/
.home_view .count_list .card_view {
  width: 23%;
  height: auto;
  margin: 0px 1% 20px;
  box-sizing: border-box;
  border: 1px solid var(--theme50);
  border-radius: 0px;
  flex: 1;
  padding: 0 1%;
  box-shadow: none;
  background: var(--theme20);
  border-top: 40px solid var(--theme2);
}

.home_view .count_list .card_view:nth-child(1) {
}
.home_view .count_list .card_view:nth-child(2) {
}
.home_view .count_list .card_view:nth-child(3) {
}
.home_view .count_list .card_view:nth-child(4) {
}
.home_view .count_list .card_view:nth-child(2n + 5) {
}
.home_view .count_list .card_view:nth-child(2n + 6) {
}
.home_view .count_list .card_view:nth-child(1):hover {
}
.home_view .count_list .card_view:nth-child(2):hover {
}
.home_view .count_list .card_view:nth-child(3):hover {
}
.home_view .count_list .card_view:nth-child(4):hover {
}
.home_view .count_list .card_view:nth-child(2n + 5):hover {
}
.home_view .count_list .card_view:nth-child(2n + 6):hover {
}

/*head 总盒子*/
.home_view .count_list .card_view .el-card__header {
  width: 100%;
  border: 0px solid rgb(238, 238, 238);
  display: none;
}
/*item*/
.home_view .count_list .card_view .el-card__header .index_card_head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  width: 100%;
  height: 10px;
}
/*标题*/
.home_view
  .count_list
  .card_view
  .el-card__header
  .index_card_head
  .card_head_title {
  font-size: 14px;
  color: rgb(51, 51, 51);
}
/*按钮盒子*/
.home_view
  .count_list
  .card_view
  .el-card__header
  .index_card_head
  .card_head_right {
  display: flex;
  align-items: center;
}
/*按钮*/
.home_view
  .count_list
  .card_view
  .el-card__header
  .index_card_head
  .card_head_right
  .showIcons {
  color: rgb(102, 102, 102);
  font-size: 20px;
  cursor: pointer;
}
/*body 总盒子*/
.home_view .count_list .card_view .el-card__body {
  padding: 0px;
  background: none;
}
/*item*/
.home_view .count_list .card_view .el-card__body .count_item {
  padding: 10px;
  text-align: left;
  display: flex;
  align-items: flex-start;
  justify-content: flex-start;
  flex-direction: column;
}
/*标题*/
.home_view .count_list .card_view .el-card__body .count_item .count_title {
  font-size: 18px;
  color: rgb(0, 0, 0);
  line-height: 2;
  display: inline-block;
  margin: 0px 10px 0px 0px;
  font-weight: 500;
  width: 100%;
  text-align: center;
}
/*数字*/
.home_view .count_list .card_view .el-card__body .count_item .count_num {
  width: 100%;
  font-size: 30px;
  color: #fac12c;
  line-height: 2;
  display: inline-block;
  font-weight: 500;
  text-align: center;
}

/*图表*/
/*总盒子*/
.home_view .card_list {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
  padding: 0px 0px 20px;
  align-items: flex-start;
  order: 11;
}
/*卡片 总盒子*/
.home_view .card_list .card_view {
  width: 48%;
  height: auto;
  margin: 0px 1% 30px;
  box-sizing: border-box;
  border: 1px solid #ddd;
  border-radius: 0px;
  padding: 20px 0px 0px;
  box-shadow: 0 0px 0px 0 rgba(0, 0, 0, 0.1);
}
/*head 总盒子*/
.home_view .card_list .card_view .el-card__header {
  width: 100%;
  border: 0px solid rgb(238, 238, 238);
  background: rgb(255, 255, 255);
  display: none;
}
/*item*/
.home_view .card_list .card_view .el-card__header .index_card_head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  width: 100%;
  height: 10px;
}
/*标题*/
.home_view
  .card_list
  .card_view
  .el-card__header
  .index_card_head
  .card_head_title {
  color: rgb(33, 33, 33);
}
/*按钮盒子*/
.home_view
  .card_list
  .card_view
  .el-card__header
  .index_card_head
  .card_head_right {
  display: none;
}
/*按钮*/
.home_view
  .card_list
  .card_view
  .el-card__header
  .index_card_head
  .card_head_right
  .showIcons {
  color: rgb(238, 238, 238);
  font-size: 20px;
  cursor: pointer;
}

/*body 总盒子*/
.home_view .card_list .card_view .el-card__body {
  padding: 0px;
  background: rgb(255, 255, 255);
}
.home_view .card_list .card_view .el-card__body .card_item {
  padding: 10px;
  text-align: center;
}

.home-calendar {
  border: 1px solid #ddd;
  box-shadow: rgba(0, 0, 0, 0.1) 0px 0px 0px;
  margin: 0px auto 30px;
  border-radius: 0px;
  color: rgb(102, 102, 102);
  background: #fff;
  width: calc(100% - 30px);
  font-size: inherit;
  height: auto;
  padding: 0 0 10px;
  order: 2;
}
.home-calendar .header {
  padding: 17px 40px;
  border-color: rgba(126, 96, 16, 0.1);
  flex-wrap: wrap;
  background: #fff;
  border-width: 0px 0px 1px;
  display: flex;
  width: 100%;
  border-style: solid;
  justify-content: space-between;
  height: auto;
}
.home-calendar .header .btn {
  cursor: pointer;
  border: 0px solid rgb(153, 153, 153);
  padding: 0px 0px 0px 12px;
  align-items: center;
  color: #333;
  border-radius: 4px;
  display: flex;
  width: auto;
  font-size: 16px;
  justify-content: center;
}
.home-calendar .header .title {
  padding: 0px 10px;
  font-size: 24px;
  align-items: center;
  justify-content: center;
  display: flex;
  color: #333;
}
.home-calendar table {
  width: 100%;
  padding: 0px 0px 20px;
  height: auto;
}
.home-calendar tbody,
thead {
  width: 100%;
}
.home-calendar tr {
  width: 100%;
  align-items: center;
  justify-content: center;
  display: flex;
}
.home-calendar th {
  align-items: center;
  flex: 1;
  display: flex;
  line-height: 50px;
  justify-content: center;
}
.home-calendar td {
  cursor: pointer;
  padding: 6px 12px 6px;
  flex: 1;
  display: flex;
  justify-content: center;
  text-align: center;
}
.home-calendar td.today .text {
  width: 80%;
  height: 80%;
  padding: 5px 0;
  background: var(--theme80);
  color: #fff;
  border-radius: 0px;
}
.home-calendar td.festival .text {
  width: 80%;
  height: 80%;
  padding: 5px 0;
  background: var(--theme20);
  border-radius: 0px;
}
</style>
