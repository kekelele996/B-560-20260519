import dayjs from 'dayjs'

export const STUDENT_STATUS = {
  NOT_SUBMITTED: 0,
  PENDING: 1,
  APPROVED: 2,
  REJECTED: 3
}

export const STUDENT_STATUS_MAP = {
  [STUDENT_STATUS.NOT_SUBMITTED]: { text: '未提交', type: 'info' },
  [STUDENT_STATUS.PENDING]: { text: '待审核', type: 'warning' },
  [STUDENT_STATUS.APPROVED]: { text: '已通过', type: 'success' },
  [STUDENT_STATUS.REJECTED]: { text: '已退回', type: 'danger' }
}

export const STUDENT_STATUS_OPTIONS = Object.entries(STUDENT_STATUS_MAP).map(
  ([value, { text }]) => ({ label: text, value: Number(value) })
)

export const SUBMISSION_STATUS = {
  PENDING: 0,
  APPROVED: 1,
  REJECTED: 2
}

export const SUBMISSION_STATUS_MAP = {
  [SUBMISSION_STATUS.PENDING]: { text: '待审核', type: 'warning' },
  [SUBMISSION_STATUS.APPROVED]: { text: '已通过', type: 'success' },
  [SUBMISSION_STATUS.REJECTED]: { text: '已退回', type: 'danger' }
}

export const SUBMISSION_STATUS_OPTIONS = Object.entries(SUBMISSION_STATUS_MAP).map(
  ([value, { text }]) => ({ label: text, value: Number(value) })
)

export function getStudentStatusText(status) {
  return STUDENT_STATUS_MAP[status]?.text ?? '未知'
}

export function getStudentStatusType(status) {
  return STUDENT_STATUS_MAP[status]?.type ?? 'info'
}

export function getSubmissionStatusText(status) {
  return SUBMISSION_STATUS_MAP[status]?.text ?? '未知'
}

export function getSubmissionStatusType(status) {
  return SUBMISSION_STATUS_MAP[status]?.type ?? 'info'
}

export function formatDate(date, fmt = 'YYYY-MM-DD HH:mm') {
  return date ? dayjs(date).format(fmt) : '-'
}

export const STUDENT_QUERY_DEFAULTS = {
  page: 1,
  size: 10,
  studentNo: '',
  name: '',
  className: '',
  status: null
}

export const SUBMISSION_QUERY_DEFAULTS = {
  page: 1,
  size: 10,
  status: null
}

export function resetQuery(query, defaults) {
  for (const key of Object.keys(defaults)) {
    query[key] = defaults[key]
  }
}
