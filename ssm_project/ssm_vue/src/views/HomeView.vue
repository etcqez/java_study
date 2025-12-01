<template>

  <!--  搜索-->
  <div>
    <div style="margin: 10px 5px">
      <el-button type="primary" @click="add">新增</el-button>
      <el-button>其它</el-button>
    </div>
    <div style="margin: 10px 5px">
      <el-input v-model="search" style="width: 30%" placeholder="请输入关键字"/>
      <el-button style="margin-left: 10px" type="primary" @click="list">检索</el-button>
    </div>

    <!--    表格正文-->
    <el-table :data="tableData" stripe style="width: 100%">
      <el-table-column prop="id" label="ID" sortable></el-table-column>
      <el-table-column prop="name" label="家居名"></el-table-column>
      <el-table-column prop="maker" label="厂家"></el-table-column>
      <el-table-column prop="price" label="价格"></el-table-column>
      <el-table-column prop="sales" label="销量"></el-table-column>
      <el-table-column prop="stock" label="库存"></el-table-column>
      <el-table-column fixed="right" label="操作" min-width="100">
        <template #default="scope">
          <el-button type="text" @click="handleEdit(scope.row)">编辑</el-button>

<!--          删除弹出框-->
          <el-popconfirm title="确认删除吗" @confirm="handleDel(scope.row.id)">
            <template #reference>
              <el-button type="danger" size="small">删除</el-button>
            </template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>

    <!--    对话框-->
    <el-dialog
        v-model="dialogVisible"
        title="提示"
        width="30%"
    >
      <!--      <el-form :model="form" :rules="rules" label-width="120px">-->
      <el-form :model="form" :rules="rules" ref="form" label-width="120px">
        <el-form-item label="家居名" prop="name">
          <el-input v-model="form.name" style="width: 50%"></el-input>
          {{ serverValidErrors.name }}
        </el-form-item>
        <el-form-item label="厂商" prop="maker">
          <el-input v-model="form.maker" style="width: 50%"></el-input>
          {{ serverValidErrors.maker }}
        </el-form-item>
        <el-form-item label="价格" prop="price">
          <el-input v-model="form.price" style="width: 50%"></el-input>
          {{ serverValidErrors.price }}
        </el-form-item>
        <el-form-item label="销量" prop="sales">
          <el-input v-model="form.sales" style="width: 50%"></el-input>
          {{ serverValidErrors.sales }}
        </el-form-item>
        <el-form-item label="库存" prop="stock">
          <el-input v-model="form.stock" style="width: 50%"></el-input>
          {{ serverValidErrors.stock }}
        </el-form-item>
      </el-form>
      <!--      对话框按钮-->
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取 消</el-button>
          <el-button type="primary" @click="save">确 定</el-button>
        </span>
      </template>
    </el-dialog>

<!--    分页-->
    <div style="margin: 10px">
      <el-pagination
          @size-change="handlePageSizeChange"
          @current-change="handleCurrenChange"
          :current-page="currentPage"
          :page-sizes="[2,5,10]"
          :page-size="pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total"/>
    </div>
  </div>
</template>

<script>
// @ is an alias to /src
import request from "@/utils/request";

export default {
  name: 'HomeView',
  components: {},
  data() {
    return {
      //存放后端校验的错误信息
      serverValidErrors: {},
      currentPage: 1,//当前页
      pageSize: 5,//每页显示记录数
      total: 10,//共有多少记录
      search: '',
      dialogVisible: false,
      form: {},
      tableData: [],
      rules: {
        name: [
          {required: true, message: '请输入家居名', trigger: 'blur'}
        ],
        maker: [
          {required: true, message: '请输入制造商名', trigger: 'blur'}
        ],
        price: [
          {required: true, message: '请输入价格', trigger: 'blur'},
          {pattern: /^([1-9]\d*|0)(\.\d+)?$/, message: "请输入数字", trigger: "blur"}
        ],
        sales: [
          {required: true, message: '请输入销量', trigger: 'blur'},
          {pattern: /^([1-9]\d*|0)$/, message: "请输入数字", trigger: "blur"}
        ],
        stock: [
          {required: true, message: '请输入库存', trigger: 'blur'},
          {pattern: /^([1-9]\d*|0)$/, message: "请输入数字", trigger: "blur"}
        ],

      }
    }
  },
  created() {
    this.list()
  },
  methods: {
    add() {//显示添加对话框
      this.dialogVisible = true
      this.form = {}
      // this.$refs['form'].resetFields()
      //清空上次前端校验信息
      // 等待DOM更新完成后重置表单
      this.$nextTick(() => {
        this.$refs['form']?.resetFields()
      })
      //清空上次后端校验信息
      this.serverValidErrors = {}
    },

    //代表点击了“确定”提交表单
    save() {//将填写的表单数据，发送给后端

      //有id，表示修改
      if (this.form.id) {
        request.put("/api/update", this.form).then(res => {
          console.log(res)
          if (res.code === 200) {//修改成功
            //提示一个成功的消息框
            this.$message(
                {
                  type: "success",
                  message: "更新成功"
                }
            )
          } else {
            this.$message(
                {
                  type: "error",
                  message: "更新失败"
                }
            )
          }
          this.dialogVisible = false

          //添加完成后刷新数据
          this.list()
        })
      } else {

        //新增
        //表单验证是否通过
        //valid就是表单校验后返回的结果
        this.$refs['form'].validate((valid) => {

          //这里我们让前端校验放行，测试后端校验的效果，测试完毕，再修改回来
          // valid = true
          if (valid) {//如果校验通过
            request.post("/api/save", this.form).then(res => {

              // 后端验证成功
              if (res.code === 200) {
                this.dialogVisible = false
                //添加完成后刷新数据
                this.list()

                //后端校验失败
              } else if (res.code === 400) {

                this.serverValidErrors.name = res.extend.errMsg.name
                this.serverValidErrors.maker = res.extend.errMsg.maker
                this.serverValidErrors.price = res.extend.errMsg.price
                this.serverValidErrors.sales = res.extend.errMsg.sales
                this.serverValidErrors.stock = res.extend.errMsg.stock
              }
            })
          } else {
            this.$message(
                {
                  type: "error",
                  message: "验证失败，不提交"
                }
            )
            return false //放弃提交
          }
        })
      }
    },
    //list方法应该是自动触发
    list() {
      // request.get("/api/furns").then(res => {
      //   console.log("res-", res)
      //   //根据console输出的数据结构来查看
      //   this.tableData = res.extend.furnList
      // })
      //请求分页接口
      request.get("/api/furnsByConditionPage", {
        params: {//指定请求携带的参数
          pageNum: this.currentPage,
          pageSize: this.pageSize,
          search: this.search
        }
      }).then(res => {
        this.tableData = res.extend.pageInfo.list
        this.total = res.extend.pageInfo.total
      })
    },
    handleEdit(row) {
      // console.log('row--',row)

      // 第一种方式
      //JSON.stringify(row)将row转成json字符串
      //JSON.parse(JSON.stringify(row))
      //将json字符串转成json对象
      // this.form = JSON.parse(JSON.stringify(row))
      // this.dialogVisible = true

      // 第二种方式
      request.get("/api/find/" + row.id).then(res => {
        console.log("res", res)
        this.form = res.extend.furn
        this.dialogVisible = true
      })
    },
    handleDel(id) {
      // console.log("id = ",id)
      request.delete("/api/del/" + id).then(res => {
        if (res.code === 200) {
          this.$message(
              {
                type: "success",
                message: res.msg
              }
          )
        } else {
          this.$message(
              {
                type: "error",
                message: res.msg
              }
          )
        }
        this.list()
      })
    },
    handleCurrenChange(pageNum) {//处理分页请求
      // console.log("pageNum = ",pageNum)
      this.currentPage = pageNum
      this.list()
    },
    handlePageSizeChange(pageZise) {
      this.pageSize = pageZise
      this.list()
    }
  }
}
</script>
