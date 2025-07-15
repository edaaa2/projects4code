<template>
  <div class="forum">
    <headers></headers>
    <div class="attractions1">
      <div class="attractions2">
        <el-input size="small" style="width:300px;margin-left:20px" v-model="search.title"
                  placeholder="请输入资讯"></el-input>
        <el-button size="small" style="margin-left:20px" type="primary" plain @click="searchPage">搜索</el-button>
      </div>
      <div class="forum1">
        <div class="forum2" v-for="(item,index) in tableData" :key="index" @click="toInfo(item.id)">
          {{ index + 1 }}.{{ item.title }}
        </div>
      </div>
      <el-pagination
          background
          :page-size="search.pageSize"
          layout="prev, pager, next"
          @current-change="handleCurrentChange"
          :total="total">
      </el-pagination>
    </div>
    <bottoms></bottoms>
  </div>
</template>

<script>
import {getSysForumPage} from '../../api/api'
import headers from '@/components/header'
import bottoms from '@/components/bottom'

export default {
  data() {
    return {
      search: {
        title: "",
        pageSize: 12,
        pageNumber: 1,
      },
      total: 100,
      tableData: [],
    }
  },
  components: {
    headers,
    bottoms
  },
  methods: {
    searchPage() {
      this.pageNumber = 1
      
    },
    getSysForumPage() {

    },
    toInfo(id) {
      
    },
    handleCurrentChange(val) {
      this.search.pageNumber = val
      
    },
  },
  created() {

  },
  mounted() {
    this.getSysForumPage()
  }
}
</script>

<style scoped>
@import url('../../assets/css/forum.css');
</style>