<template>
  <div class="app-container">
    <el-card shadow="hover" title="读者事务预约">
      <!-- 借书预约表单 -->
      <el-form :model="borrowForm" ref="borrowForm" label-width="120px" class="mt20" :rules="borrowRules">
        <el-form-item label="读者ID" prop="rdId">
          <el-input v-model="borrowForm.rdId" placeholder="请输入读者ID（借书证号）" />
        </el-form-item>
        <el-form-item label="图书条码号" prop="bkCode">
          <el-input v-model="borrowForm.bkCode" placeholder="请输入图书条码号" />
        </el-form-item>
        <el-form-item label="预约说明" prop="reason">
          <el-input v-model="borrowForm.reason" type="textarea" rows="3" placeholder="可选：填写借书原因" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitBorrow">提交借书预约</el-button>
        </el-form-item>
      </el-form>

      <el-divider content-position="left">还书预约</el-divider>

      <!-- 还书预约表单 -->
      <el-form :model="returnForm" ref="returnForm" label-width="120px" class="mt20" :rules="returnRules">
        <el-form-item label="读者ID" prop="rdId">
          <el-input v-model="returnForm.rdId" placeholder="请输入读者ID（借书证号）" />
        </el-form-item>
        <el-form-item label="图书条码号" prop="bkCode">
          <el-input v-model="returnForm.bkCode" placeholder="请输入图书条码号" />
        </el-form-item>
        <el-form-item label="是否遗失" prop="isLost">
          <el-radio-group v-model="returnForm.isLost">
            <el-radio label="0">正常还书</el-radio>
            <el-radio label="1">图书遗失</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="罚款减免金额" prop="reduceMoney" v-if="returnForm.isLost === '1'">
          <el-input v-model="returnForm.reduceMoney" type="number" placeholder="可选：填写减免金额（元）" />
        </el-form-item>
        <el-form-item label="预约说明" prop="reason">
          <el-input v-model="returnForm.reason" type="textarea" rows="3" placeholder="可选：填写还书说明（如遗失原因）" />
        </el-form-item>
        <el-form-item>
          <el-button type="success" @click="submitReturn" v-hasPermi="['bms:borrow:doReturn']">提交还书预约</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import { submitBorrow, submitReturn } from "@/api/bms/appointment"

export default {
  name: "ReaderReserve",
  data() {
    return {
      // 借书预约表单
      borrowForm: {
        rdId: null,
        bkCode: "",
        reason: ""
      },
      // 还书预约表单
      returnForm: {
        rdId: null,
        bkCode: "",
        isLost: "0",
        reduceMoney: 0,
        reason: ""
      },
      // 表单校验规则
      borrowRules: {
        rdId: [{ required: true, message: "读者ID不能为空", trigger: "blur" }],
        bkCode: [{ required: true, message: "图书条码号不能为空", trigger: "blur" }]
      },
      returnRules: {
        rdId: [{ required: true, message: "读者ID不能为空", trigger: "blur" }],
        bkCode: [{ required: true, message: "图书条码号不能为空", trigger: "blur" }]
      }
    }
  },
  methods: {
    // 提交借书预约
    submitBorrow() {
      this.$refs.borrowForm.validate(valid => {
        if (valid) {
          submitBorrow(this.borrowForm).then(response => {
            this.$modal.msgSuccess(response.msg)
            this.borrowForm = { rdId: null, bkCode: "", reason: "" }
          }).catch(() => {
            this.$modal.msgError("预约提交失败")
          })
        }
      })
    },
    // 提交还书预约
    submitReturn() {
      this.$refs.returnForm.validate(valid => {
        if (valid) {
          submitReturn(this.returnForm).then(response => {
            this.$modal.msgSuccess(response.msg)

            this.$nextTick(() => {
              this.$refs.returnForm.resetFields()
              this.returnForm.isLost = "0" // 强制回到“正常还书”
            })
          })
        }
      })
    }
  }
}
</script>

<style scoped>
.el-form {
  max-width: 800px;
}
.el-divider {
  margin: 20px 0;
}
</style>
