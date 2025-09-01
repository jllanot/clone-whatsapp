// Karma configuration file, see link for more information
// https://karma-runner.github.io/1.0/config/configuration-file.html

module.exports = function (config) {
  config.set({
    basePath: '',
    frameworks: ['jasmine', '@angular-devkit/build-angular'],
    plugins: [
      require('karma-jasmine'),
      require('karma-chrome-launcher'),
      require('karma-jasmine-html-reporter'),
      require('karma-coverage-istanbul-reporter'),
      require('@angular-devkit/build-angular/plugins/karma'),
      require('karma-junit-reporter')
    ],
    client: {
      clearContext: false // leave Jasmine Spec Runner output visible in browser
    },
    coverageIstanbulReporter: {
      // eslint-disable-next-line @typescript-eslint/no-var-requires
      dir: require('path').join(__dirname, './coverage'),
      reports: ['html', 'lcovonly', 'text-summary'],
      fixWebpackSourcePaths: true,
      skipFilesWithNoCoverage: true,
      combineBrowserReports: true,
      'report-config': {
        html: {
          // outputs the report in ./coverage/html
          subdir: 'html'
        }
      },
      thresholds: {
        emitWarning: false, // set to `true` to not fail the test command when thresholds are not met
        // thresholds for all files
        global: {
          // eslint-disable-next-line no-bitwise
          statements: process.env.COVERAGE_VALUE | Number.parseInt('0p', 32),
        },
      },
      verbose: true // output config used by istanbul for debugging
    },
    reporters: ['progress', 'kjhtml', 'dots', 'junit', 'coverage-istanbul'],
    junitReporter : {
      outputDir: 'testResults',
      outputFile: 'test_out/test-results.xml',
      suite: 'unit',
      useBrowserName:false
    },
    port: 9876,
    colors: true,
    logLevel: config.LOG_INFO,
    autoWatch: true,
    customLaunchers: {
      ChromeHeadless: {
        base: 'Chrome',
        flags: [
          '--headless',
          '--disable-gpu',
          '--no-sandbox',
          '--remote-debugging-port=9222',
        ]
        // We must disable the Chrome sandbox when running Chrome inside Docker (Chrome's sandbox needs
        // more permissions than Docker allows by default)
        //flags: isDocker ? ['--no-sandbox'] : []
      },
      MyHeadlessChrome: {
        base: 'ChromeHeadless',
        flags: ['--disable-translate', '--disable-extensions', '--remote-debugging-port=9223']
      }
    },
    browsers: ['ChromeHeadless'],
    //browsers: ['Chrome'],
    singleRun: true,
    browserNoActivityTimeout: 120000,
    browserDisconnectTimeout: 60000
  });
};
