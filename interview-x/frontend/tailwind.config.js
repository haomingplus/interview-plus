/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{js,ts,jsx,tsx}",
  ],
  darkMode: 'class',
  theme: {
    extend: {
      colors: {
        'x-blue': '#1d9bf0',
        'x-blue-hover': '#1a8cd8',
        'x-dark': '#000000',
        'x-dark-secondary': '#16181c',
        'x-dark-hover': '#1d1f23',
        'x-border': '#2f3336',
        'x-gray': '#71767b',
        'x-light-gray': '#eff3f4',
        'x-green': '#00ba7c',
        'x-pink': '#f91880',
        'x-orange': '#ff7a00',
      },
      fontFamily: {
        sans: ['-apple-system', 'BlinkMacSystemFont', 'Segoe UI', 'Roboto', 'Helvetica', 'Arial', 'sans-serif'],
      },
    },
  },
  plugins: [],
}
