export const StudentStatus = {
  NOT_SUBMITTED: 0,
  PENDING: 1,
  APPROVED: 2,
  REJECTED: 3,

  getText(status) {
    const texts = {
      [this.NOT_SUBMITTED]: '未提交',
      [this.PENDING]: '待审核',
      [this.APPROVED]: '已通过',
      [this.REJECTED]: '已退回'
    }
    return texts[status] || '未知'
  },

  getType(status) {
    const types = {
      [this.NOT_SUBMITTED]: 'info',
      [this.PENDING]: 'warning',
      [this.APPROVED]: 'success',
      [this.REJECTED]: 'danger'
    }
    return types[status] || 'info'
  },

  getOptions() {
    return [
      { label: '未提交', value: this.NOT_SUBMITTED },
      { label: '待审核', value: this.PENDING },
      { label: '已通过', value: this.APPROVED },
      { label: '已退回', value: this.REJECTED }
    ]
  },

  canSubmit(status) {
    return status === this.NOT_SUBMITTED || status === this.REJECTED
  }
}

export const SubmissionStatus = {
  PENDING: 0,
  APPROVED: 1,
  REJECTED: 2,

  getText(status) {
    const texts = {
      [this.PENDING]: '待审核',
      [this.APPROVED]: '已通过',
      [this.REJECTED]: '已退回'
    }
    return texts[status] || '未知'
  },

  getType(status) {
    const types = {
      [this.PENDING]: 'warning',
      [this.APPROVED]: 'success',
      [this.REJECTED]: 'danger'
    }
    return types[status] || 'info'
  },

  getOptions() {
    return [
      { label: '待审核', value: this.PENDING },
      { label: '已通过', value: this.APPROVED },
      { label: '已退回', value: this.REJECTED }
    ]
  },

  canReview(status) {
    return status === this.PENDING
  },

  toStudentStatus(submissionStatus) {
    if (submissionStatus === this.APPROVED) {
      return StudentStatus.APPROVED
    }
    if (submissionStatus === this.REJECTED) {
      return StudentStatus.REJECTED
    }
    return StudentStatus.PENDING
  }
}
