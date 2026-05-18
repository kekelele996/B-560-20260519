import dayjs from 'dayjs'

export const STUDENT_STATUS = {
  NOT_SUBMITTED: 0,
  PENDING_REVIEW: 1,
  APPROVED: 2,
  REJECTED: 3,
}

export const SUBMISSION_STATUS = {
  PENDING_REVIEW: 0,
  APPROVED: 1,
  REJECTED: 2,
}

const STUDENT_STATUS_MAP = {
  [STUDENT_STATUS.NOT_SUBMITTED]: { text: '未提交', type: 'info' },
  [STUDENT_STATUS.PENDING_REVIEW]: { text: '待审核', type: 'warning' },
  [STUDENT_STATUS.APPROVED]: { text: '已通过', type: 'success' },
  [STUDENT_STATUS.REJECTED]: { text: '已退回', type: 'danger' },
}

const SUBMISSION_STATUS_MAP = {
  [SUBMISSION_STATUS.PENDING_REVIEW]: { text: '待审核', type: 'warning' },
  [SUBMISSION_STATUS.APPROVED]: { text: '已通过', type: 'success' },
  [SUBMISSION_STATUS.REJECTED]: { text: '已退回', type: 'danger' },
}

export function getStudentStatusText(status) {
  return STUDENT_STATUS_MAP[status]?.text || '未知'
}

export function getStudentStatusType(status) {
  return STUDENT_STATUS_MAP[status]?.type || 'info'
}

export function getSubmissionStatusText(status) {
  return SUBMISSION_STATUS_MAP[status]?.text || '未知'
}

export function getSubmissionStatusType(status) {
  return SUBMISSION_STATUS_MAP[status]?.type || 'info'
}

export function createQuery(options = {}) {
  return {
    page: 1,
    size: 10,
    ...options,
  }
}

export function formatDate(date) {
  return date ? dayjs(date).format('YYYY-MM-DD HH:mm') : '-'
}
