<template>
  <div class="home">
    <!-- 系统介绍 -->
    <el-card class="system-intro" shadow="hover">
      <div slot="header" class="intro-header">
        <h1 class="system-title">包车信息管理系统</h1>
        <p class="system-subtitle">专业运输企业解决方案</p>
      </div>
      <!-- 用户信息 -->
      <div>
        <el-row :gutter="15" class="user-info-row">
          <el-col :md="24" :lg="24" :xl="24" class="mb15">
            <el-card shadow="hover" class="user-card">
              <div slot="header" class="user-header">
                <span class="header-title">{{ $t('message.card.title1') }}</span>
              </div>
              <div class="user-item">
                <div class="user-item-left">
                  <img src="../../img/bus1.png" class="user-avatar" />
                </div>
                <div class="user-item-right overflow">
                  <el-row>
                    <el-col :span="24" class="right-title mb15 one-text-overflow"
                    >{{ currentTime }}，{{ getUserInfos.userName }}，{{ dailyMessage }}
                    </el-col>
                    <el-col :span="24">
                      <el-col :xs="12" :sm="12" :md="8" class="right-l-v">
                        <div class="right-label">昵称：</div>
                        <div class="right-value">{{userInfo.userName}}</div>
                      </el-col>
                      <el-col :xs="12" :sm="12" :md="16" class="right-l-v">
                        <div class="right-label">身份：</div>
                        <div class="right-value">{{ userInfo.userName === 'admin' ? '超级管理' : '普通用户' }}</div>
                      </el-col>
                    </el-col>
                    <el-col :span="24" class="mt5">
                      <el-col :xs="12" :sm="12" :md="8" class="right-l-v">
                        <div class="right-label one-text-overflow">IP：</div>
                        <div class="right-value one-text-overflow">{{userInfo.loginIp}}</div>
                      </el-col>
                      <el-col :xs="12" :sm="12" :md="16" class="right-l-v">
                        <div class="right-label one-text-overflow">时间：</div>
                        <div class="right-value one-text-overflow">{{ userInfo.time }}</div>
                      </el-col>
                    </el-col>
                  </el-row>
                </div>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </div>
      <div class="intro-content">
        <p class="system-desc">专为运输企业打造的全方位管理平台，集成三大核心功能模块，助力企业数字化转型，提升运营效率与服务质量。</p>

        <div class="features-container">
          <div class="feature-card">
            <div class="feature-icon">
              <i class="el-icon-s-order"></i>
            </div>
            <h3 class="feature-title">用户登录管理</h3>
            <p class="feature-desc">安全验证，用户身份管理。</p>
          </div>

          <div class="feature-card">
            <div class="feature-icon">
              <i class="el-icon-truck"></i>
            </div>
            <h3 class="feature-title">驾驶员资料管理</h3>
            <p class="feature-desc">驾驶员信息录入与维护。</p>
          </div>

          <div class="feature-card">
            <div class="feature-icon">
              <i class="el-icon-money"></i>
            </div>
            <h3 class="feature-title">电子二维码生成</h3>
            <p class="feature-desc">快速生成车辆电子二维码。</p>
          </div>

          <div class="feature-card">
            <div class="feature-icon">
              <i class="el-icon-money"></i>
            </div>
            <h3 class="feature-title">包车电子凭证下载</h3>
            <p class="feature-desc">凭证文件导出与保存。</p>
          </div>
        </div>
      </div>
    </el-card>
    <!-- 推荐 -->
    <!--    <el-card shadow="hover" class="recommend-card">-->
    <!--      <div slot="header" class="recommend-header">-->
    <!--        <span class="header-title">{{ $t('message.card.title4') }}</span>-->
    <!--        <el-button class="home-card-more" type="text" @click="onOpenGithub">{{ $t('message.card.title5') }}</el-button>-->
    <!--      </div>-->
    <!--      <el-row :gutter="15" class="home-recommend-row">-->
    <!--        <el-col :sm="24" :md="12" :lg="12" :xl="12" v-for="(v, k) in recommendList" :key="k">-->
    <!--          <div class="home-recommend recommend-item" :style="{ 'background-color': v.bg }">-->
    <!--            <i :class="`${v.icon} recommend-icon`" :style="{ color: v.iconColor }"></i>-->
    <!--            <div class="home-recommend-auto">-->
    <!--              <div class="recommend-title">{{ v.title }}</div>-->
    <!--              <div class="home-recommend-msg">{{ v.msg }}</div>-->
    <!--            </div>-->
    <!--          </div>-->
    <!--        </el-col>-->
    <!--      </el-row>-->
    <!--    </el-card>-->
  </div>
</template>

<script>
import * as echarts from 'echarts';
import Scroll from 'vue-seamless-scroll';
import { CountUp } from 'countup.js';
import { Session } from '@/utils/storage';
import { formatAxis } from '@/utils/formatTime';
import { recommendList, chartsRightList, newsInfoList, dailyMessage } from './mock';
export default {
  name: 'home',
  components: { Scroll },
  data() {
    return {
      recommendList,
      chartsRightList,
      newsInfoList,
      userInfo: {},
      dailyMessage: {},
      charts: {
        theme: '',
        bgColor: '',
      },
      global: {
        homeChartOne: null,
        homeChartTwo: null,
        homeCharThree: null,
        dispose: [null, '', undefined],
      },
    };
  },
  created() {
    this.initUserInfo();
    this.initDailyMessage();
  },
  computed: {
    currentTime() {
      return formatAxis(new Date());
    },
    optionSingleHeight() {
      return {
        singleHeight: 28,
        limitMoveNum: 8,
        waitTime: 2000,
      };
    },
    getUserInfos() {
      return this.$store.state.userInfos.userInfos;
    },
  },
  mounted() {
    this.initHomeStock();
    this.initHomeLaboratory();
    this.initHomeOvertime();
    this.initNumCountUp();
  },
  methods: {
    // 初始化数字滚动
    initNumCountUp() {
      this.$nextTick(() => {
        new CountUp('titleNum1', Math.random() * 100000).start();
        new CountUp('titleNum2', Math.random() * 100000).start();
        new CountUp('titleNum3', Math.random() * 100000).start();
      });
    },
    // 库存作业
    initHomeStock() {
      if (!this.global.dispose.some((b) => b === this.global.homeChartOne)) this.global.homeChartOne.dispose();
      this.global.homeChartOne = echarts.init(this.$refs.homeStockRef, this.charts.theme);
      const option = {
        backgroundColor: this.charts.bgColor,
        grid: {
          top: 50,
          right: 20,
          bottom: 30,
          left: 30,
        },
        tooltip: {
          trigger: 'item',
        },
        legend: {
          left: 'center',
        },
        series: [
          {
            name: '邮件营销',
            type: 'pie',
            radius: ['40%', '70%'],
            avoidLabelOverlap: false,
            itemStyle: {
              borderRadius: 10,
              borderColor: '#fff',
              borderWidth: 2,
            },
            data: [
              { value: 580, name: '邮件营销' },
              { value: 300, name: '视频广告' },
              { value: 230, name: '联盟广告' },
            ],
            top: 30,
          },
        ],
      };
      this.global.homeChartOne.setOption(option);
      window.addEventListener('resize', () => {
        this.global.homeChartOne.resize();
      });
    },
    // 履约情况
    initHomeLaboratory() {
      if (!this.global.dispose.some((b) => b === this.global.homeChartTwo)) this.global.homeChartTwo.dispose();
      this.global.homeChartTwo = echarts.init(this.$refs.homeLaboratoryRef, this.charts.theme);
      const option = {
        backgroundColor: this.charts.bgColor,
        grid: {
          top: 50,
          right: 20,
          bottom: 30,
          left: 30,
        },
        tooltip: {
          trigger: 'axis',
        },
        legend: {
          data: ['预购队列', '最新成交价'],
          right: 13,
        },
        xAxis: {
          data: ['衬衫', '羊毛衫', '雪纺衫', '裤子', '高跟鞋', '袜子'],
        },
        yAxis: [
          {
            type: 'value',
            name: '价格',
          },
        ],
        series: [
          {
            name: '预购队列',
            type: 'bar',
            data: [5, 20, 36, 10, 10, 20],
          },
          {
            name: '最新成交价',
            type: 'line',
            data: [15, 20, 16, 20, 30, 8],
          },
        ],
      };
      this.global.homeChartTwo.setOption(option);
      window.addEventListener('resize', () => {
        this.global.homeChartTwo.resize();
      });
    },
    // 缺货监控
    initHomeOvertime() {
      if (!this.global.dispose.some((b) => b === this.global.homeCharThree)) this.global.homeCharThree.dispose();
      this.global.homeCharThree = echarts.init(this.$refs.homeOvertimeRef, this.charts.theme);
      const option = {
        backgroundColor: this.charts.bgColor,
        grid: {
          top: 50,
          right: 20,
          bottom: 30,
          left: 30,
        }, tooltip: {
          trigger: 'axis',
        },
        legend: {
          data: ['订单数量', '超时数量', '在线数量', '预警数量'],
          right: 13,
        },
        xAxis: {
          data: ['1月', '2月', '3月', '4月', '5月', '6月', '7月', '8月', '9月', '10月', '11月', '12月'],
        },
        yAxis: [
          {
            type: 'value',
            name: '数量',
          },
        ],
        series: [
          {
            name: '订单数量',
            type: 'bar',
            data: [5, 20, 36, 10, 10, 20, 11, 13, 10, 9, 17, 19],
          },
          {
            name: '超时数量',
            type: 'bar',
            data: [15, 12, 26, 15, 11, 16, 31, 13, 5, 16, 13, 15],
          },
          {
            name: '在线数量',
            type: 'line',
            data: [15, 20, 16, 20, 30, 8, 16, 19, 12, 18, 19, 14],
          },
          {
            name: '预警数量',
            type: 'line',
            data: [10, 10, 13, 12, 15, 18, 19, 10, 12, 15, 11, 17],
          },
        ],
      };
      this.global.homeCharThree.setOption(option);
      window.addEventListener('resize', () => {
        this.global.homeCharThree.resize();
      });
    },
    // 随机语录
    initDailyMessage() {
      this.dailyMessage = dailyMessage[Math.floor(Math.random() * dailyMessage.length)];
    },
    // 初始化登录信息
    initUserInfo() {
      if (!Session.get('userInfo')) return false;
      this.userInfo = Session.get('userInfo');
    },
    // 消息通知当前项点击
    onNewsInfoListClick(v) {
      window.open(v.link);
    },
    // 跳转到 github
    onOpenGithub() {
      window.open('https://github.com/yzcheng90/x-springboot-ui');
    },
  },
  watch: {
    // 监听 vuex 数据变化
    '$store.state.themeConfig.themeConfig.isIsDark': {
      handler(isIsDark) {
        this.$nextTick(() => {
          this.charts.theme = isIsDark ? 'dark' : '';
          this.charts.bgColor = isIsDark ? 'transparent' : '';
          setTimeout(() => {
            this.initHomeStock();
          }, 500);
          setTimeout(() => {
            this.initHomeLaboratory();
          }, 700);
          setTimeout(() => {
            this.initHomeOvertime();
          }, 1000);
        });
      },
      deep: true,
      immediate: true,
    },
  },
};
</script>

<style scoped lang="scss">
/* 系统介绍区域样式 */
.system-intro {
  margin-bottom: 25px;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
  transition: all 0.3s ease;

  &:hover {
    box-shadow: 0 8px 24px rgba(0, 0, 0, 0.08);
  }

  .intro-header {
    text-align: center;
    padding: 20px 0;
    border-bottom: 1px solid #f0f0f0;

    .system-title {
      font-size: 28px;
      font-weight: 600;
      color: #2c3e50;
      margin-bottom: 8px;
    }

    .system-subtitle {
      font-size: 16px;
      color: #666;
      opacity: 0.9;
    }
  }

  .intro-content {
    padding: 30px 25px;

    .system-desc {
      font-size: 16px;
      line-height: 1.6;
      color: #444;
      text-align: center;
      margin-bottom: 35px;
      max-width: 800px;
      margin-left: auto;
      margin-right: auto;
    }

    .features-container {
      display: flex;
      justify-content: space-between;
      flex-wrap: wrap;
      gap: 20px;

      .feature-card {
        flex: 1;
        min-width: 280px;
        padding: 25px;
        background-color: #f9fafb;
        border-radius: 8px;
        transition: all 0.3s ease;

        &:hover {
          transform: translateY(-5px);
          box-shadow: 0 6px 15px rgba(0, 0, 0, 0.05);
        }

        .feature-icon {
          width: 56px;
          height: 56px;
          border-radius: 50%;
          background-color: #e8f4fd;
          display: flex;
          align-items: center;
          justify-content: center;
          margin-bottom: 18px;

          i {
            font-size: 24px;
            color: #1677ff;
          }
        }

        .feature-title {
          font-size: 18px;
          font-weight: 500;
          color: #2c3e50;
          margin-bottom: 12px;
        }

        .feature-desc {
          font-size: 14px;
          line-height: 1.5;
          color: #666;
        }
      }
    }
  }
}

/* 用户信息区域样式 */
.user-info-row {
  margin-bottom: 25px;

  .user-card {
    border-radius: 12px;
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);
    transition: all 0.3s ease;

    &:hover {
      box-shadow: 0 8px 24px rgba(0, 0, 0, 0.08);
    }

    .user-header {
      .header-title {
        font-size: 18px;
        font-weight: 500;
        color: #2c3e50;
      }
    }

    .user-item {
      display: flex;
      align-items: center;

      .user-item-left {
        .user-avatar {
          width: 80px;
          height: 80px;
          border-radius: 50%;
          object-fit: cover;
          border: 3px solid #f0f0f0;
        }
      }

      .user-item-right {
        margin-left: 20px;
        flex: 1;

        .right-title {
          font-size: 16px;
          color: #333;
          font-weight: 500;
        }

        .right-l-v {
          display: flex;
          align-items: center;
          margin-bottom: 8px;

          .right-label {
            font-size: 14px;
            color: #666;
            width: 70px;
            flex-shrink: 0;
          }

          .right-value {
            font-size: 14px;
            color: #333;
            flex: 1;
          }
        }
      }
    }
  }
}

/* 推荐区域样式 */
.recommend-card {
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.05);

  .recommend-header {
    display: flex;
    justify-content: space-between;
    align-items: center;

    .header-title {
      font-size: 18px;
      font-weight: 500;
      color: #2c3e50;
    }

    .home-card-more {
      color: #1677ff;
      font-size: 14px;

      &:hover {
        color: #0b66d9;
        text-decoration: underline;
      }
    }
  }

  .home-recommend-row {
    margin-top: 15px;
  }

  .recommend-item {
    padding: 20px;
    border-radius: 10px;
    margin-bottom: 20px;
    transition: all 0.3s ease;
    display: flex;
    align-items: center;

    &:hover {
      transform: translateY(-3px);
      box-shadow: 0 6px 15px rgba(0, 0, 0, 0.08);
    }

    .recommend-icon {
      font-size: 28px;
      margin-right: 15px;
    }

    .recommend-title {
      font-size: 16px;
      font-weight: 500;
      color: #2c3e50;
      margin-bottom: 5px;
    }

    .home-recommend-msg {
      font-size: 14px;
      color: #666;
    }
  }
}

/* 全局样式调整 */
.el-card {
  border: none;
  overflow: hidden;
}

.el-card__header {
  padding: 18px 20px;
  border-bottom: 1px solid #f0f0f0;
}

/* 响应式调整 */
@media (max-width: 768px) {
  .features-container {
    flex-direction: column;
  }

  .user-item {
    flex-direction: column;
    text-align: center;

    .user-item-right {
      margin-left: 0;
      margin-top: 15px;
    }

    .right-l-v {
      justify-content: center;
    }
  }
}
</style>
