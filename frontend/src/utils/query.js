export const DEFAULT_PAGE = 1
export const DEFAULT_SIZE = 10
export const DEFAULT_SIZE_OPTIONS = [10, 20, 50, 100]

export function createPaginationQuery(extraFields = {}) {
  return {
    page: DEFAULT_PAGE,
    size: DEFAULT_SIZE,
    ...extraFields
  }
}

export function resetQuery(query, extraDefaults = {}) {
  query.page = DEFAULT_PAGE
  query.size = DEFAULT_SIZE
  Object.keys(extraDefaults).forEach((key) => {
    query[key] = extraDefaults[key]
  })
}

export const StudentQuery = {
  create() {
    return createPaginationQuery({
      studentNo: '',
      name: '',
      className: '',
      status: null
    })
  },

  reset(query) {
    resetQuery(query, {
      studentNo: '',
      name: '',
      className: '',
      status: null
    })
  }
}

export const SubmissionQuery = {
  create() {
    return createPaginationQuery({
      status: null
    })
  },

  reset(query) {
    resetQuery(query, {
      status: null
    })
  }
}
