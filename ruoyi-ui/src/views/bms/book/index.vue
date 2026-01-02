<template>
  <div class="app-container">
    <!-- 1. 搜索表单（查询用）：绑定queryParams -->
    <el-form
      :model="queryParams"
      ref="queryForm"
      size="small"
      :inline="true"
      v-show="showSearch"
      label-width="120px"
      class="book-search-form"
    >
      <el-form-item label="图书条码号" prop="bkCode">
        <el-input
          v-model="queryParams.bkCode"
          placeholder="请输入图书条码号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="书名" prop="bkName">
        <el-input
          v-model="queryParams.bkName"
          placeholder="请输入书名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="作者" prop="bkAuthor">
        <el-input
          v-model="queryParams.bkAuthor"
          placeholder="请输入作者"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="出版社" prop="bkPress">
        <el-input
          v-model="queryParams.bkPress"
          placeholder="请输入出版社"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="出版日期" prop="bkDatePress">
        <el-date-picker clearable
                        v-model="queryParams.bkDatePress"
                        type="date"
                        value-format="yyyy-MM-dd"
                        placeholder="请选择出版日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="图书状态" prop="bkStatus">
        <el-select v-model="queryParams.bkStatus" placeholder="请选择图书状态">
          <el-option label="在馆" value="在馆"></el-option>
          <el-option label="借出" value="借出"></el-option>
          <el-option label="遗失" value="遗失"></el-option>
          <el-option label="变卖" value="变卖"></el-option>
          <el-option label="销毁" value="销毁"></el-option>
        </el-select>
      </el-form-item>
      <!-- 搜索按钮组 -->
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 2. 操作按钮栏（新增/修改/删除/导出） -->
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['bms:book:add']"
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
          v-hasPermi="['bms:book:edit']"
        >修改</el-button>
      </el-col>

      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete()"
          v-hasPermi="['bms:book:remove']"
        >删除</el-button>
      </el-col>

      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['bms:book:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <!-- 3. 图书数据表格 -->
    <el-table v-loading="loading" :data="bookList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="图书序号" align="center" prop="bkId" />
      <el-table-column label="图书条码号" align="center" prop="bkCode" />
      <el-table-column label="书名" align="center" prop="bkName" />
      <el-table-column label="作者" align="center" prop="bkAuthor" />
      <el-table-column label="出版社" align="center" prop="bkPress" />
      <el-table-column label="出版日期" align="center" prop="bkDatePress" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.bkDatePress, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="ISBN" align="center" prop="bkIsbn" />
      <el-table-column label="分类号" align="center" prop="bkCatalog" />
      <el-table-column label="语言" align="center" prop="bkLanguage">
        <template slot-scope="scope">
          <span v-if="scope.row.bkLanguage === 0">中文</span>
          <span v-else-if="scope.row.bkLanguage === 1">英文</span>
          <span v-else-if="scope.row.bkLanguage === 2">日文</span>
          <span v-else-if="scope.row.bkLanguage === 3">俄文</span>
          <span v-else-if="scope.row.bkLanguage === 4">德文</span>
          <span v-else-if="scope.row.bkLanguage === 5">法文</span>
        </template>
      </el-table-column>
      <el-table-column label="页数" align="center" prop="bkPages" />
      <el-table-column label="单价" align="center" prop="bkPrice" />
      <el-table-column label="入馆日期" align="center" prop="bkDateIn" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.bkDateIn, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="图书状态" align="center" prop="bkStatus" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['bms:book:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['bms:book:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 4. 分页组件 -->
    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 5. 弹窗表单（新增/修改用）：绑定form -->
    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
      <el-form
        ref="form"
        :model="form"
        :rules="rules"
        label-width="150px"
        class="book-dialog-form"
      >
        <el-form-item label="图书条码号" prop="bkCode">
          <el-input v-model="form.bkCode" placeholder="请输入图书条码号" />
        </el-form-item>
        <el-form-item label="书名" prop="bkName">
          <el-input v-model="form.bkName" placeholder="请输入书名" />
        </el-form-item>
        <el-form-item label="作者" prop="bkAuthor">
          <el-input v-model="form.bkAuthor" placeholder="请输入作者" />
        </el-form-item>
        <el-form-item label="出版社" prop="bkPress">
          <el-input v-model="form.bkPress" placeholder="请输入出版社" />
        </el-form-item>
        <el-form-item label="出版日期" prop="bkDatePress">
          <el-date-picker clearable
                          v-model="form.bkDatePress"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择出版日期"
                          required>
          </el-date-picker>
        </el-form-item>
        <el-form-item label="ISBN" prop="bkIsbn">
          <el-input v-model="form.bkIsbn" placeholder="请输入ISBN书号" />
        </el-form-item>
        <el-form-item label="分类号" prop="bkCatalog">
          <el-input v-model="form.bkCatalog" placeholder="请输入分类号（如TP311.13）" />
        </el-form-item>
        <el-form-item label="语言" prop="bkLanguage">
          <el-select v-model="form.bkLanguage" placeholder="请选择语言" required>
            <el-option label="中文" :value="0"></el-option>
            <el-option label="英文" :value="1"></el-option>
            <el-option label="日文" :value="2"></el-option>
            <el-option label="俄文" :value="3"></el-option>
            <el-option label="德文" :value="4"></el-option>
            <el-option label="法文" :value="5"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="页数" prop="bkPages">
          <el-input v-model="form.bkPages" placeholder="请输入页数" />
        </el-form-item>
        <el-form-item label="单价" prop="bkPrice">
          <el-input v-model.number="form.bkPrice" type="number" placeholder="请输入单价（如59.5）" />
        </el-form-item>
        <el-form-item label="入馆日期" prop="bkDateIn">
          <el-date-picker clearable
                          v-model="form.bkDateIn"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择入馆日期"
                          required>
          </el-date-picker>
        </el-form-item>
        <el-form-item label="内容简介" prop="bkBrief">
          <el-input v-model="form.bkBrief" type="textarea" rows="3" placeholder="请输入内容简介" />
        </el-form-item>
        <el-form-item label="图书状态" prop="bkStatus">
          <el-select v-model="form.bkStatus" placeholder="请选择图书状态" required>
            <el-option label="在馆" value="在馆"></el-option>
            <el-option label="借出" value="借出"></el-option>
            <el-option label="遗失" value="遗失"></el-option>
            <el-option label="变卖" value="变卖"></el-option>
            <el-option label="销毁" value="销毁"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <!-- 弹窗按钮组 -->
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listBook, getBook, delBook,  delBookBatch, addBook, updateBook, exportBook } from "@/api/bms/book"
export default {
  name: "Book",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      bookList: [],
      title: "",
      open: false,
      // 查询参数对象（搜索表单用）
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        bkCode: null,
        bkName: null,
        bkAuthor: null,
        bkPress: null,
        bkDatePress: null,
        bkIsbn: null,
        bkCatalog: null,
        bkLanguage: null,
        bkStatus: null,
      },
      // 表单提交对象（弹窗表单用）
      form: {},
      // 表单校验规则
      rules: {
        bkCode: [
          { required: true, message: "图书条码号不能为空", trigger: "blur" },
          { min: 1, max: 20, message: "图书条码号长度不能超过20个字符", trigger: "blur" }
        ],
        bkName: [
          { required: true, message: "书名不能为空", trigger: "blur" },
          { min: 1, max: 50, message: "书名长度不能超过50个字符", trigger: "blur" }
        ],
        bkAuthor: [
          { required: true, message: "作者不能为空", trigger: "blur" },
          { min: 1, max: 30, message: "作者姓名长度不能超过30个字符", trigger: "blur" }
        ],
        bkPress: [
          { required: true, message: "出版社不能为空", trigger: "blur" },
          { min: 1, max: 50, message: "出版社名称长度不能超过50个字符", trigger: "blur" }
        ],
        bkDatePress: [
          { required: true, message: "出版日期不能为空", trigger: "blur" }
        ],
        bkIsbn: [
          { required: true, message: "ISBN不能为空", trigger: "blur" },
          { min: 10, max: 15, message: "ISBN长度应为10-15个字符", trigger: "blur" }
        ],
        bkLanguage: [
          { required: true, message: "请选择语言", trigger: "change" }
        ],
        bkPrice: [
          { required: true, message: "单价不能为空", trigger: "blur" },
          { type: "number", message: "单价必须为数字", trigger: "blur" }
        ],
        bkDateIn: [
          { required: true, message: "入馆日期不能为空", trigger: "blur" }
        ],
        bkStatus: [
          { required: true, message: "请选择图书状态", trigger: "change" }
        ]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询图书列表 */
    getList() {
      this.loading = true
      listBook(this.queryParams).then(response => {
        this.bookList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    /** 取消操作 */
    cancel() {
      this.open = false
      this.reset()
    },
    /** 表单重置 */
    reset() {
      this.form = {
        bkId: null,
        bkCode: null,
        bkName: null,
        bkAuthor: null,
        bkPress: null,
        bkDatePress: null,
        bkIsbn: null,
        bkCatalog: null,
        bkLanguage: 0,
        bkPages: null,
        bkPrice: null,
        bkDateIn: null,
        bkBrief: null,
        bkCover: null,
        bkStatus: "在馆",
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      }
      this.resetForm("form")
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    /** 多选框选中数据 */
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.bkId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加图书信息"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset()
      const bkId = row.bkId || this.ids
      getBook(bkId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改图书信息"
      })
    },
    /** 提交表单 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.bkId != null) {
            updateBook(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addBook(this.form).then(response => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },

    handleDelete(row) {
      const bkIds = row ? [row.bkId] : this.ids

      if (!bkIds || bkIds.length === 0) {
        this.$modal.msgWarning("请选择要删除的数据")
        return
      }

      this.$modal.confirm('是否确认删除？')
        .then(() => delBook(bkIds))
        .then(() => {
          this.getList()
          this.$modal.msgSuccess("删除成功")
        })
    }
    ,
    /** 导出按钮操作 */
    handleExport() {
      this.download('bms/book/export', {
        ...this.queryParams
      }, `book_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>

<style scoped>
/* 搜索表单样式：控制间距和宽度 */
.book-search-form .el-form-item {
  margin-right: 20px;
  white-space: nowrap;
  margin-bottom: 10px;
}
.book-search-form .el-input,
.book-search-form .el-select,
.book-search-form .el-date-picker {
  width: 200px;
}

/* 弹窗表单样式：控制纵向间距 */
.book-dialog-form .el-form-item {
  margin-bottom: 18px;
  white-space: nowrap;
}
.book-dialog-form .el-input,
.book-dialog-form .el-select,
.book-dialog-form .el-date-picker,
.book-dialog-form .el-textarea {
  width: 90%;
}
</style>
