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
      <el-form :model="form" :rules="rules" ref="form" label-width="120px">
        <el-form-item label="家居名" prop="name">
          <el-input v-model="form.name" style="width: 50%"></el-input>
          <!--          {{ serverValidErrors.name }}-->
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
      serverValidErrors: {},
      currentPage: 1,//当前页
      pageSize: 5,//每页显示记录数
      total: 10,//共有多少记录
      search: '',
      dialogVisible: false,
      form: {},
      tableData: [],
    }
  },
  created() {
    this.list()
  },
  methods: {
    handlePageSizeChange(pageSize) {
      this.pageSize = pageSize
      this.list()
    },
    handleCurrenChange(currentPage){
      this.currentPage = currentPage
      this.list()
    },
    handleDel(id) {
      // console.log("id = ",id)
      request.delete("/api/del/" + id).then(res => {
        if (res.code === "200") {
          this.$message(
              {
                type: "success",
                message: "删除成功"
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
    save(){
      if(!this.form.id) {
        request.post("/api/save", this.form).then(
            res => {
              console.log("res = ", res)
              this.dialogVisible = false
              this.list()
            }
        )
      } else {
        request.put("/api/update",this.form).then(
            res => {
              console.log("res = ", res);
              if (res.code === "200") {//修改成功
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
              this.list()
              this.dialogVisible = false
            }
        )
      }
    },
    //list方法应该是自动触发
    list() {
      // request.get("/api/furns").then(res => {
      //   console.log("res-", res)
      //   //根据console输出的数据结构来查看
      //   this.tableData = res.data
      // })
      request.get("/api/furnsByPage",{
        params: {
          pageNum: this.currentPage,
          pageSize: this.pageSize
        }
      }).then(res => {
        console.log("res = ", res);
        this.tableData = res.data.records
        this.total = res.data.total
      })
    },
    handleEdit(row) {
      request.get("/api/find/" + row.id).then(res => {
        console.log("res", res)
        this.form = res.data
        this.dialogVisible = true
      })
    },
    add() {
      this.dialogVisible = true
    }
  }
}
</script>
