module.exports = {
	env: {
		browser: true,
		node: true,
	},
	extends: [
		'eslint:recommended',
		// 'plugin:vue/vue3-essential', // Lv1
		// 'plugin:vue/vue3-strongly-recommended', // Lv2
		'plugin:vue/vue3-recommended', // Lv3
		'plugin:prettier/recommended',
	],
	parser: 'vue-eslint-parser',
	parserOptions: {
		parser: '@babel/eslint-parser',
		sourceType: 'module',
		vueFeatures: {
			filter: true,
			interpolationAsNonHTML: true,
			styleCSSVariableInjection: true,
		},
	},
	globals: {
		$: true,
	},
	plugins: [],
	rules: {},
};
