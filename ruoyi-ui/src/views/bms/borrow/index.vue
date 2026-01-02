<template>
  <div class="app-container">
    <!-- 搜索表单 -->
    <el-form
      :model="queryParams"
      ref="queryForm"
      size="small"
      inline
      label-width="80px"
      class="mb8"
    >
      <el-form-item label="读者ID" prop="rdId">
        <el-input v-model="queryParams.rdId" placeholder="请输入读者ID" clearable />
      </el-form-item>

      <el-form-item label="条码号" prop="bkCode">
        <el-input v-model="queryParams.bkCode" placeholder="请输入图书条码号" clearable />
      </el-form-item>

      <el-form-item label="预约类型" prop="reserveType">
        <el-select v-model="queryParams.reserveType" placeholder="请选择预约类型" clearable>
          <el-option label="借书" value="借书" />
          <el-option label="还书" value="还书" />
        </el-select>
      </el-form-item>

      <el-form-item label="预约状态" prop="reserveStatus">
        <el-select v-model="queryParams.reserveStatus" placeholder="请选择预约状态" clearable>
          <el-option label="待审核" value="待审核" />
          <el-option label="通过" value="通过" />
          <el-option label="驳回" value="驳回" />
        </el-select>
      </el-form-item>

      <el-form-item>
        <el-button
          type="primary"
          icon="el-icon-search"
          size="mini"
          @click="handleQuery"
          v-hasPermi="['bms:borrow:manage']"
        >搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 预约列表 -->
    <el-table
      v-loading="loading"
      :data="reserveList"
      border
      fit
      highlight-current-row
    >
<!--      <el-table-column label="预约ID" prop="reserveId" align="center" width="80" />-->
      <el-table-column label="读者ID" prop="rdId" align="center" width="80" />
      <el-table-column label="读者姓名" prop="rdName" align="center" width="120" />
      <el-table-column label="图书条码号" prop="bkCode" align="center" width="150" />
      <el-table-column label="图书名称" prop="bkName" align="center" width="200" />

      <!-- 预约类型 -->
      <el-table-column label="预约类型" align="center" width="100">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.reserveType === '借书'" type="primary">借书</el-tag>
          <el-tag v-else type="success">还书</el-tag>
        </template>
      </el-table-column>

      <!-- 预约状态 -->
      <el-table-column label="预约状态" align="center" width="100">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.reserveStatus === '待审核'" type="warning">待审核</el-tag>
          <el-tag v-else-if="scope.row.reserveStatus === '通过'" type="success">通过</el-tag>
          <el-tag v-else type="danger">驳回</el-tag>
        </template>
      </el-table-column>

      <!-- 还书附加信息（修正的关键点） -->
      <el-table-column label="还书信息" align="center" width="120">
        <template slot-scope="scope">
          <el-tag
            v-if="scope.row.reserveType === '还书'"
            type="info"
            size="mini"
          >
            遗失：{{ scope.row.isLost === 1 ? '是' : '否' }}
          </el-tag>
          <span v-else>-</span>
        </template>
      </el-table-column>

<!--      <el-table-column label="预约时间" prop="reserveDate" align="center" width="180" />-->
<!--      <el-table-column label="预约说明" prop="reason" align="center" width="200" />-->
      <el-table-column label="审核人" prop="auditUserName" align="center" width="120" />
      <el-table-column label="审核备注" prop="auditRemark" align="center" width="200" />

      <!-- 操作 -->
      <el-table-column label="操作" align="center" width="180">
        <template slot-scope="scope">
          <el-button
            v-if="scope.row.reserveStatus === '待审核'"
            size="mini"
            type="success"
            icon="el-icon-check"
            @click="handleAuditPass(scope.row)"
            v-hasPermi="['bms:borrow:manage']"
          >通过</el-button>
          <el-button
            v-if="scope.row.reserveStatus === '待审核'"
            size="mini"
            type="danger"
            icon="el-icon-close"
            @click="handleAuditReject(scope.row)"
          >驳回</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <pagination
      v-show="total > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 审核弹窗 -->
    <el-dialog :title="auditTitle" :visible.sync="auditOpen" width="400px">
      <el-form :model="auditForm" ref="auditForm" label-width="80px">
        <el-form-item label="审核备注">
          <el-input
            v-model="auditForm.auditRemark"
            type="textarea"
            rows="3"
            placeholder="请输入审核备注（驳回需说明原因）"
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="auditOpen = false">取消</el-button>
        <el-button type="primary" @click="submitAudit">确认</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listReserve, auditReserve } from "@/api/bms/borrow"

export default {
  name: "BorrowTransaction",
  data() {
    return {
      loading: true,
      total: 0,
      reserveList: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        rdId: null,
        bkCode: "",
        reserveType: "",
        reserveStatus: ""
      },
      auditOpen: false,
      auditTitle: "",
      auditForm: {
        reserveId: null,
        status: "",
        auditRemark: ""
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listReserve(this.queryParams).then(res => {
        this.reserveList = res.rows
        this.total = res.total
        this.loading = false
      })
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.queryParams = {
        pageNum: 1,
        pageSize: 10,
        rdId: null,
        bkCode: "",
        reserveType: "",
        reserveStatus: ""
      }
      this.getList()
    },
    handleAuditPass(row) {
      this.auditTitle = "审核通过"
      this.auditForm = {
        reserveId: row.reserveId,
        status: "通过",
        auditRemark: "审核通过"
      }
      this.auditOpen = true
    },
    handleAuditReject(row) {
      this.auditTitle = "审核驳回"
      this.auditForm = {
        reserveId: row.reserveId,
        status: "驳回",
        auditRemark: ""
      }
      this.auditOpen = true
    },
    submitAudit() {
      auditReserve(this.auditForm).then(res => {
        this.$modal.msgSuccess(res.msg)
        this.auditOpen = false
        this.getList()
      })
    }
  }
}
</script>

<style scoped>
.el-table .el-tag {
  margin-right: 0;
}
</style>
