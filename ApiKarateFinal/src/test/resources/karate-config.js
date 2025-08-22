function fn() {
  var config = {
    baseUrl: 'https://jsonplaceholder.typicode.com'
  };
  karate.configure('logPrettyRequest', true);
  karate.configure('logPrettyResponse', true);
  return config;
}
