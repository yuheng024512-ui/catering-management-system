/**
 * 时间格式化工具
 * 将 ISO 格式时间 "2026-05-28T21:06:07" 转换为 "2026-05-28 / 21:06:07"
 */
export function formatDateTime(dateStr) {
  if (!dateStr) return ''
  return dateStr.replace('T', ' / ')
}
