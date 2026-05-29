<template>
  <div class="forum-page">
    <div class="page-container">
      <div class="section-header">
        <h2>论坛交流</h2>
        <div class="section-line"></div>
      </div>
      <el-table :data="posts" border style="width: 100%;" @row-click="handleRowClick">
        <el-table-column type="index" label="序号" width="70" />
        <el-table-column prop="title" label="标题">
          <template #default="{ row }">
            <span class="clickable-title">{{ row.title }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="userName" label="作者" width="120" />
        <el-table-column prop="viewCount" label="浏览量" width="100" />
        <el-table-column label="发布时间" width="180">
          <template #default="{ row }">{{ formatDateTime(row.createTime) }}</template>
        </el-table-column>
      </el-table>
      <div v-if="posts.length === 0" class="empty-state">暂无帖子</div>
      <div class="pagination-container">
        <el-pagination
          v-model:current-page="page"
          :page-size="10"
          :total="total"
          layout="prev, pager, next"
          @current-change="fetchPosts"
        />
      </div>
    </div>

    <!-- 帖子详情弹窗 -->
    <el-dialog v-model="showDetail" :title="currentPost.title" width="600px">
      <div class="post-detail">
        <div class="post-meta">
          <span>作者：{{ currentPost.userName }}</span>
          <span>浏览量：{{ currentPost.viewCount }}</span>
          <span>发布时间：{{ formatDateTime(currentPost.createTime) }}</span>
        </div>
        <el-divider />
        <div class="post-content">{{ currentPost.content }}</div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { getForumPostList } from '../../api/forum'
import { formatDateTime } from '../../utils/format'

const posts = ref([])
const page = ref(1)
const total = ref(0)
const showDetail = ref(false)
const currentPost = reactive({ title: '', content: '', userName: '', viewCount: 0, createTime: '' })

const fetchPosts = async () => {
  try {
    const res = await getForumPostList({ page: page.value, size: 10 })
    posts.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    console.error('获取论坛帖子失败:', error)
  }
}

const handleRowClick = (row) => {
  Object.assign(currentPost, row)
  showDetail.value = true
}

onMounted(() => fetchPosts())
</script>

<style scoped>
.forum-page { min-height: calc(100vh - 60px); background: #f5f7fa; }
.page-container { max-width: 1200px; margin: 0 auto; padding: 20px; }
.section-header { text-align: center; margin-bottom: 30px; }
.section-header h2 { font-size: 24px; color: #333; margin-bottom: 10px; }
.section-line { width: 60px; height: 3px; background: #409EFF; margin: 0 auto; }
.pagination-container { display: flex; justify-content: center; margin-top: 20px; }
.empty-state { text-align: center; color: #999; padding: 40px; }
.clickable-title { color: #409EFF; cursor: pointer; }
.clickable-title:hover { text-decoration: underline; }
.post-detail { padding: 10px 0; }
.post-meta { display: flex; gap: 20px; color: #999; font-size: 14px; }
.post-content { font-size: 16px; color: #333; line-height: 1.8; white-space: pre-wrap; }
</style>
