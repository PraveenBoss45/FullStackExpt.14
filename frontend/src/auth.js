const STORAGE_KEY = 'loggedInUser'

export function saveLoggedInUser(user) {
  localStorage.setItem(STORAGE_KEY, JSON.stringify(user))
}

export function getLoggedInUser() {
  const rawValue = localStorage.getItem(STORAGE_KEY)
  return rawValue ? JSON.parse(rawValue) : null
}

export function clearLoggedInUser() {
  localStorage.removeItem(STORAGE_KEY)
}
