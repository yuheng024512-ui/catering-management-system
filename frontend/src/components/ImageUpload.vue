<template>
  <div class="image-upload">
    <el-upload
      class="upload-area"
      :show-file-list="false"
      :before-upload="beforeUpload"
      :http-request="handleUpload"
      accept="image/*"
    >
      <img v-if="modelValue" :src="modelValue" class="preview-image" />
      <div v-else class="upload-placeholder">
        <el-icon size="28"><Plus /></el-icon>
        <span>点击上传图片</span>
      </div>
    </el-upload>
    <div v-if="modelValue" class="url-display">
      <el-input v-model="urlInput" placeholder="或直接输入图片URL" @change="handleUrlChange" size="small">
        <template #append>
          <el-button @click="clearImage">清除</el-button>
        </template>
      </el-input>
    </div>
  </div>
</template>

<script setup>
import { ref, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { uploadImage } from '../api/upload'

const props = defineProps({
  modelValue: { type: String, default: '' }
})

const emit = defineEmits(['update:modelValue'])
const urlInput = ref(props.modelValue)

watch(() => props.modelValue, (val) => {
  urlInput.value = val
})

const beforeUpload = (file) => {
  const isImage = file.type.startsWith('image/')
  const isLt10M = file.size / 1024 / 1024 < 10
  if (!isImage) { ElMessage.error('只能上传图片文件'); return false }
  if (!isLt10M) { ElMessage.error('图片大小不能超过10MB'); return false }
  return true
}

const handleUpload = async (options) => {
  try {
    const res = await uploadImage(options.file)
    emit('update:modelValue', res.data)
    ElMessage.success('上传成功')
  } catch (error) {
    ElMessage.error('上传失败')
  }
}

const handleUrlChange = (val) => {
  emit('update:modelValue', val)
}

const clearImage = () => {
  emit('update:modelValue', '')
  urlInput.value = ''
}
</script>

<style scoped>
.image-upload { display: flex; flex-direction: column; gap: 8px; }
.upload-area { width: 120px; height: 120px; }
.upload-area :deep(.el-upload) { width: 100%; height: 100%; border: 1px dashed #d9d9d9; border-radius: 6px; cursor: pointer; overflow: hidden; }
.upload-area :deep(.el-upload:hover) { border-color: #409EFF; }
.preview-image { width: 100%; height: 100%; object-fit: cover; }
.upload-placeholder { width: 100%; height: 100%; display: flex; flex-direction: column; align-items: center; justify-content: center; color: #8c939d; gap: 4px; }
.upload-placeholder span { font-size: 12px; }
.url-display { width: 300px; }
</style>
