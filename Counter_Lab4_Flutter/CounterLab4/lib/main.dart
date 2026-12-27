 import 'dart:async';
import 'package:flutter/material.dart';

void main() => runApp(const CounterApp());

class CounterApp extends StatelessWidget {
  const CounterApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Counter Application',
      debugShowCheckedModeBanner: false,
      theme: ThemeData(useMaterial3: true, scaffoldBackgroundColor: const Color(0xFFFFF9FF)),
      home: const CounterHomePage(),
    );
  }
}

class CounterHomePage extends StatefulWidget {
  const CounterHomePage({super.key});

  @override
  State<CounterHomePage> createState() => _CounterHomePageState();
}

class _CounterHomePageState extends State<CounterHomePage> {
  int _counter = 0;
  Timer? _timer;
  bool get _isRunning => _timer?.isActive ?? false;

  void _startCounter() {
    if (_isRunning) return;
    setState(() => _counter = 1);
    _timer = Timer.periodic(const Duration(seconds: 1), (_) {
      if (!mounted) return;
      setState(() => _counter++);
    });
  }

  void _stopCounter() {
    _timer?.cancel();
    _timer = null;
    setState(() {});
  }

  @override
  void dispose() {
    _timer?.cancel();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    const purple = Color(0xFF7251AC);
    return Scaffold(
      body: SafeArea(
        child: Column(
          children: [
            const SizedBox(height: 100),
            const Text('COUNTER APPLICATION',
              textAlign: TextAlign.center,
              style: TextStyle(fontSize: 23, fontWeight: FontWeight.bold, color: Color(0xFF191919))),
            const SizedBox(height: 80),
            Text(_counter == 0 ? 'Counter Value' : '$_counter',
              style: const TextStyle(fontSize: 23, color: Color(0xFF555555))),
            const SizedBox(height: 120),
            SizedBox(width: 142, height: 58,
              child: ElevatedButton(
                onPressed: _isRunning ? null : _startCounter,
                style: ElevatedButton.styleFrom(backgroundColor: purple,
                  disabledBackgroundColor: purple.withOpacity(0.45),
                  foregroundColor: Colors.white, disabledForegroundColor: Colors.white70,
                  shape: const StadiumBorder()),
                child: const Text('START', style: TextStyle(fontWeight: FontWeight.w600)),
              ),
            ),
            const SizedBox(height: 68),
            SizedBox(width: 142, height: 58,
              child: ElevatedButton(
                onPressed: _isRunning ? _stopCounter : null,
                style: ElevatedButton.styleFrom(backgroundColor: purple,
                  disabledBackgroundColor: purple.withOpacity(0.45),
                  foregroundColor: Colors.white, disabledForegroundColor: Colors.white70,
                  shape: const StadiumBorder()),
                child: const Text('STOP', style: TextStyle(fontWeight: FontWeight.w600)),
              ),
            ),
          ],
        ),
      ),
    );
  }
}
