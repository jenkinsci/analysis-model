def configurations = [
  [ platform: "linux", jdk: "21" ],
  [ platform: "windows", jdk: "25" ]
]

def params = [
    failFast: false,
    forkCount: '1C',
    pit: [skip: false, sourceCodeRetention: 'LAST_BUILD'],
    configurations: configurations,
    checkstyle: [qualityGates: [[threshold: 1, type: 'NEW', unstable: true]]],
    pmd: [qualityGates: [[threshold: 1, type: 'NEW', unstable: true]]],
    jacoco: [sourceCodeRetention: 'MODIFIED']
    ]

buildPlugin(params)
