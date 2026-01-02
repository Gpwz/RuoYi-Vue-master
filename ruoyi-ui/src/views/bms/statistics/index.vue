<template>
  <div class="app-container">
    <el-row :gutter="20">
      <el-col :span="12">
        <div ref="langChart" style="height:400px" />
      </el-col>
      <el-col :span="12">
        <div ref="catalogChart" style="height:400px" />
      </el-col>
    </el-row>

    <el-divider />
    <el-form
      :model="queryParams"
      ref="queryForm"
      size="small"
      :inline="true"
      label-width="68px"
    >
      <el-form-item label="书名" prop="bookName">
        <el-input
          v-model="queryParams.bookName"
          placeholder="请输入书名"
          clearable
          style="width: 200px"
        />
      </el-form-item>

      <el-form-item label="分类号" prop="catalog">
        <el-input
          v-model="queryParams.catalog"
          placeholder="请输入分类号"
          clearable
          style="width: 200px"
        />
      </el-form-item>

      <el-form-item>
        <el-button type="primary" icon="el-icon-search" @click="handleQuery">
          查询
        </el-button>
        <el-button icon="el-icon-refresh" @click="resetQuery">
          重置
        </el-button>
      </el-form-item>
    </el-form>

    <el-table :data="borrowTable" border>
      <el-table-column prop="bookName" label="书名" />
      <el-table-column prop="author" label="作者" />
      <el-table-column prop="press" label="出版社" />
      <el-table-column prop="catalog" label="分类号" />
      <el-table-column prop="totalCount" label="馆藏数量" />
      <el-table-column prop="borrowCount" label="借阅次数" />
    </el-table>

    <el-divider />

    <div ref="periodChart" style="height:400px" />
  </div>
</template>
<script>

import * as echarts from 'echarts'
import { getBookStat, getBorrowStat, getPeriodStat } from '@/api/bms/statistics'

export default {
  data() {
    return {
      queryParams: {
        bookName: '',
        catalog: ''
      },
      borrowTable: []
    }
  }
,
  mounted() {
    this.loadBookStat()
    this.loadBorrowStat()
    this.loadPeriodStat()
  },
  methods: {
    loadBookStat() {
      getBookStat().then(res => {
        this.drawPie(this.$refs.langChart, res.data.language, '图书语言分布')
        this.drawPie(this.$refs.catalogChart, res.data.catalog, '图书分类分布')
      })
    },
    loadPeriodStat() {
      getPeriodStat().then(res => {
        const chart = echarts.init(this.$refs.periodChart)

        chart.setOption({
          title: {
            text: '借阅时段统计',
            left: 'center'
          },
          tooltip: {
            trigger: 'axis'
          },
          legend: {
            data: ['借书', '还书'],
            right: 20,
            top: 20
          },
          grid: {
            left: '3%',
            right: '4%',
            bottom: '3%',
            containLabel: true
          },
          xAxis: {
            type: 'category',
            data: res.data.map(i => i.period),
            axisTick: { alignWithLabel: true }
          },
          yAxis: {
            type: 'value',
            minInterval: 1
          },
          series: [
            {
              name: '借书',
              type: 'line',
              smooth: true,
              data: res.data.map(i => i.borrowCount)
            },
            {
              name: '还书',
              type: 'line',
              smooth: true,
              data: res.data.map(i => i.returnCount)
            }
          ]
        })
        // 自适应窗口大小
        window.addEventListener('resize', () => {
          chart.resize()
        })
      })
    }
    ,
    drawPie(dom, data, title) {
      const chart = echarts.init(dom)
      chart.setOption({
        title: { text: title, left: 'center' },
        tooltip: { trigger: 'item' },
        series: [{
          type: 'pie',
          radius: '60%',
          data: data   // 直接用后端返回的数据
        }]
      })
    },
    handleQuery() {
      this.loadBorrowStat()
    },

    resetQuery() {
      this.$refs.queryForm.resetFields()
      this.loadBorrowStat()
    },

    loadBorrowStat() {
      getBorrowStat(this.queryParams).then(res => {
        this.borrowTable = res.data
      })
    }
  }
}
</script>
