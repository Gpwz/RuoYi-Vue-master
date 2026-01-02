<template>
  <div class="app-container">
    <!--  1. 搜索表单（查询用）：表格上方，绑定queryParams -->
    <el-form
      :model="queryParams"
      ref="queryForm"
      size="small"
      :inline="true"
      v-show="showSearch"
      label-width="120px"
      class="reader-search-form"
    >
    <el-form-item label="sys_user表用户ID" prop="sysUserId">
      <el-input
        v-model="queryParams.sysUserId"
        placeholder="请输入关联若依sys_user表的用户ID"
        clearable
        @keyup.enter.native="handleQuery"
      />
    </el-form-item>

    <el-form-item label="读者姓名" prop="rdName">
      <el-input
        v-model="queryParams.rdName"
        placeholder="请输入读者姓名"
        clearable
        @keyup.enter.native="handleQuery"
      />
    </el-form-item>

    <el-form-item label="性别" prop="rdSex">
      <el-radio-group v-model="queryParams.rdSex">  <!-- 绑定queryParams -->
        <el-radio label="男">男</el-radio>
        <el-radio label="女">女</el-radio>
      </el-radio-group>
    </el-form-item>

    <el-form-item label="读者类别" prop="rdType">
      <el-select v-model="queryParams.rdType" placeholder="请选择读者类别">  <!-- 绑定queryParams -->
        <el-option label="教师" :value="1"></el-option>
        <el-option label="本科生" :value="2"></el-option>
        <el-option label="专科生" :value="3"></el-option>
        <el-option label="硕士研究生" :value="4"></el-option>
        <el-option label="博士研究生" :value="5"></el-option>
      </el-select>
    </el-form-item>

    <el-form-item label="单位/专业/班级" prop="rdDept">
      <el-input
        v-model="queryParams.rdDept"
        placeholder="请填写单位/专业/班级"
        clearable
      />
    </el-form-item>

    <el-form-item label="联系电话" prop="rdPhone">
      <el-input
        v-model="queryParams.rdPhone"
        placeholder="请输入联系电话"
        clearable
        @keyup.enter.native="handleQuery"
      />
    </el-form-item>

    <el-form-item label="电子邮箱" prop="rdEmail">
      <el-input
        v-model="queryParams.rdEmail"
        placeholder="请输入电子邮箱"
        clearable
        @keyup.enter.native="handleQuery"
      />
    </el-form-item>

    <el-form-item label="办证日期" prop="rdDateReg">
      <el-date-picker
        clearable v-model="queryParams.rdDateReg"
        type="date"
        value-format="yyyy-MM-dd"
        placeholder="请选择办证日期">
      </el-date-picker>
    </el-form-item>

    <el-form-item label="已借书数量" prop="rdBorrowQty">
      <el-input
        v-model="queryParams.rdBorrowQty"
        placeholder="请输入已借书数量"
        clearable
        @keyup.enter.native="handleQuery"
      />
    </el-form-item>

    <el-form-item label="读者登录密码" prop="rdPwd">
      <el-input
        v-model="queryParams.rdPwd"
        placeholder="请输入读者登录密码"
        clearable
        @keyup.enter.native="handleQuery"
      />
    </el-form-item>

    <el-form-item label="角色" prop="rdAdminRoles">
      <el-select v-model="queryParams.rdAdminRoles" placeholder="请选择角色">  <!-- 绑定queryParams -->
        <el-option label="普通读者" :value="0"></el-option>
        <el-option label="借书证管理" :value="1"></el-option>
        <el-option label="图书管理" :value="2"></el-option>
        <el-option label="借阅管理" :value="4"></el-option>
        <el-option label="系统管理" :value="8"></el-option>
      </el-select>
    </el-form-item>

    <!-- 搜索表单专属按钮：搜索+重置 -->
    <el-form-item>
      <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
      <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
    </el-form-item>
    </el-form>

    <!-- 操作按钮栏（新增/修改/删除/导出） -->
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['bms:reader:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['bms:reader:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['bms:reader:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['bms:reader:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <!-- 读者数据表格 -->
    <el-table v-loading="loading" :data="readerList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="读者编号/借书证号" align="center" prop="rdId" />
      <el-table-column label="sys_user表用户ID" align="center" prop="sysUserId" />
      <el-table-column label="读者姓名" align="center" prop="rdName" />
      <el-table-column label="性别" align="center" prop="rdSex" />
      <el-table-column label="读者类别" align="center" prop="rdType" />
      <el-table-column label="单位/专业/班级" align="center" prop="rdDept" />
      <el-table-column label="联系电话" align="center" prop="rdPhone" />
      <el-table-column label="电子邮箱" align="center" prop="rdEmail" />
      <el-table-column label="办证日期" align="center" prop="rdDateReg" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.rdDateReg, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="读者照片" align="center" prop="rdPhoto" />
      <el-table-column label="证件状态" align="center" prop="rdStatus" />
      <el-table-column label="已借书数量" align="center" prop="rdBorrowQty" />
      <el-table-column label="读者登录密码" align="center" prop="rdPwd" />
      <el-table-column label="管理角色" align="center" prop="rdAdminRoles" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['bms:reader:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['bms:reader:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!--  2. 弹窗表单（新增/修改用）：被el-dialog包裹，绑定form -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form
        ref="form"
        :model="form"
        :rules="rules"
      label-width="150px" class="reader-dialog-form"
      >
      <el-form-item label="sys_user表用户ID" prop="sysUserId">
        <el-input v-model="form.sysUserId" placeholder="请输入关联若依sys_user表的用户ID" />
      </el-form-item>

      <el-form-item label="读者姓名" prop="rdName">
        <el-input v-model="form.rdName"  placeholder="请输入读者姓名" />
      </el-form-item>

      <el-form-item label="性别" prop="rdSex">
        <el-radio-group v-model="form.rdSex" required>  <!-- 绑定form -->
          <el-radio label="男">男</el-radio>
          <el-radio label="女">女</el-radio>
        </el-radio-group>
      </el-form-item>

      <el-form-item label="读者类别" prop="rdType">
        <el-select v-model="form.rdType" placeholder="请选择读者类别" required>  <!-- 绑定form -->
          <el-option label="教师" :value="1"></el-option>
          <el-option label="本科生" :value="2"></el-option>
          <el-option label="专科生" :value="3"></el-option>
          <el-option label="硕士研究生" :value="4"></el-option>
          <el-option label="博士研究生" :value="5"></el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="单位/专业/班级" prop="rdDept">
        <el-input v-model="form.rdDept" placeholder="请输入单位/专业/班级" />
      </el-form-item>

      <el-form-item label="联系电话" prop="rdPhone">
        <el-input v-model="form.rdPhone" placeholder="请输入联系电话" />
      </el-form-item>

      <el-form-item label="电子邮箱" prop="rdEmail">
        <el-input v-model="form.rdEmail" placeholder="请输入电子邮箱" />
      </el-form-item>

      <el-form-item label="办证日期" prop="rdDateReg">
        <el-date-picker
          clearable v-model="form.rdDateReg"
          type="date"
          value-format="yyyy-MM-dd"
          placeholder="请选择办证日期">
        </el-date-picker>
      </el-form-item>

      <el-form-item label="已借书数量" prop="rdBorrowQty">
        <el-input v-model="form.rdBorrowQty" placeholder="请输入已借书数量" />
      </el-form-item>

      <el-form-item label="读者登录密码" prop="rdPwd">
        <el-input v-model="form.rdPwd" placeholder="请输入读者登录密码" />
      </el-form-item>

      <el-form-item label="角色" prop="rdAdminRoles">
        <el-select v-model="form.rdAdminRoles" placeholder="请选择角色" >  <!-- 绑定form -->
          <el-option label="普通读者" :value="0"></el-option>
          <el-option label="借书证管理" :value="1"></el-option>
          <el-option label="图书管理" :value="2"></el-option>
          <el-option label="借阅管理" :value="4"></el-option>
          <el-option label="系统管理" :value="8"></el-option>
        </el-select>
      </el-form-item>
      </el-form>

      <!-- 弹窗表单专属按钮：确定+取消 -->
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listReader, getReader, delReader, addReader, updateReader } from "@/api/bms/reader"
export default {
  name: "Reader",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      readerList: [],
      title: "",
      open: false,
      // 👇 查询参数对象（搜索表单用）
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        sysUserId: null,
        rdName: null,
        rdSex: null,
        rdType: null,
        rdDept: null,
        rdPhone: null,
        rdEmail: null,
        rdDateReg: null,
        rdPhoto: null,
        rdStatus: null,
        rdBorrowQty: null,
        rdPwd: null,
        rdAdminRoles: null,
      },
      // 👇 表单提交对象（弹窗表单用）
      form: {},
      rules: {
        sysUserId: [
          { required: true, message: "关联若依sys_user表的用户ID不能为空", trigger: "blur" }
        ],
        rdDateReg: [
          { required: true, message: "办证日期不能为空", trigger: "blur" }
        ],
        rdStatus: [
          { required: true, message: "证件状态不能为空", trigger: "change" }
        ],
        rdBorrowQty: [
          { required: true, message: "已借书数量不能为空", trigger: "blur" }
        ],
        rdPwd: [
          { required: true, message: "读者登录密码不能为空", trigger: "blur" }
        ],
        rdAdminRoles: [
          { required: true, message: "管理角色", trigger: "blur" }
        ],
        // 注释掉无用的校验（表单中无这两个字段）
        // createTime: [
        //   { required: true, message: "创建时间不能为空", trigger: "blur" }
        // ],
        // updateTime: [
        //   { required: true, message: "更新时间不能为空", trigger: "blur" }
        // ],
        rdName: [
          { required: true, message: '请输入读者姓名', trigger: 'blur' }
        ],
        rdSex: [
          { required: true, message: '请选择性别', trigger: 'change' },
          { validator: (rule, value, callback) => {
              if (value === '男' || value === '女') {
                callback();
              } else {
                callback(new Error('请选择正确的性别（男/女）'));
              }
            }, trigger: 'change' }
        ],
        rdType: [
          { required: true, message: '请选择读者类别', trigger: 'change' }
        ],
        rdDept: [
          { required: true, message: '请填写单位/专业/班级', trigger: 'blur' }
        ],
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listReader(this.queryParams).then(response => {
        this.readerList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        rdId: null,
        sysUserId: null,
        rdName: null,
        rdSex: null,
        rdType: null,
        rdDept: null,
        rdPhone: null,
        rdEmail: null,
        rdDateReg: null,
        rdPhoto: null,
        rdStatus: null,
        rdBorrowQty: null,
        rdPwd: null,
        rdAdminRoles: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      }
      this.resetForm("form")
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.rdId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加读者信息（办理借书证）"
    },
    handleUpdate(row) {
      this.reset()
      const rdId = row.rdId || this.ids
      getReader(rdId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改读者信息"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.rdId != null) {
            updateReader(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addReader(this.form).then(response => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const rdIds = row.rdId || this.ids
      this.$modal.confirm('是否确认删除读者信息（吊销借书证）编号为"' + rdIds + '"的数据项？').then(function() {
        return delReader(rdIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('bms/reader/export', {
        ...this.queryParams
      }, `reader_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>

<!-- 样式：控制间距和标签不换行 -->
<style scoped>
/* 搜索表单：横向间距+统一输入框宽度 */
.reader-search-form .el-form-item {
  margin-right: 20px;  /* 部件间横向等距 */
  white-space: nowrap;  /* 标签不换行 */
  margin-bottom: 10px;  /* 换行时的纵向间距 */
}
.reader-search-form .el-input,
.reader-search-form .el-select,
.reader-search-form .el-date-picker {
  width: 250px;  /* 输入框/选择器宽度统一 */
}

/* 弹窗表单：纵向间距 */
.reader-dialog-form .el-form-item {
  margin-bottom: 18px;  /* 部件间纵向等距 */
  white-space: nowrap;  /* 标签不换行 */
}
.reader-dialog-form .el-input,
.reader-dialog-form .el-select,
.reader-dialog-form .el-date-picker {
  width: 90%;  /* 填满弹窗宽度 */
}
</style>
